package services

import (
	"fmt"
	"log"
	"ms-product-ratings/config"
	"ms-product-ratings/queue"
 

	"github.com/google/uuid"
)

 
func UpdateProductAverage(productUUID uuid.UUID, score int) (float64, error) {
	cacheKeySum := fmt.Sprintf("product_rating:%s:sum", productUUID)
	cacheKeyCount := fmt.Sprintf("product_rating:%s:count", productUUID)
	cacheKeyAvg := fmt.Sprintf("product_rating:%s", productUUID)
 
	exists, _ := config.RedisClient.Exists(config.Ctx, cacheKeySum, cacheKeyCount).Result()
	if exists == 0 {
		log.Printf("⚠️ Cache keys missing for %s — enqueueing rebuild", productUUID) 
		select {
		case queue.RecalcQueue <- productUUID:
			log.Printf("📤 Enqueued %s for cache rebuild (async)", productUUID)
		default:
			log.Printf("⚠️ Queue full, skipping enqueue for %s", productUUID)
		}
	}
 
	newSum, _ := config.RedisClient.IncrBy(config.Ctx, cacheKeySum, int64(score)).Result()
	newCount, _ := config.RedisClient.Incr(config.Ctx, cacheKeyCount).Result()
 
	newAvg := float64(newSum) / float64(newCount)
	if err := config.RedisClient.Set(config.Ctx, cacheKeyAvg, fmt.Sprintf("%.2f", newAvg), 0).Err(); err != nil {
		log.Printf("⚠️ Error saving average to Redis: %v", err)
		return 0, err
	}

	return newAvg, nil
}
 
func GetProductAverage(productUUID uuid.UUID) (string, bool) {
	cacheKey := fmt.Sprintf("product_rating:%s", productUUID)
	val, err := config.RedisClient.Get(config.Ctx, cacheKey).Result()
	if err != nil {
		return "", false
	}
	return val, true
}

func SaveProductStatsToCache(productUUID uuid.UUID, total, count int64, avg float64) error {
	cacheKeySum := fmt.Sprintf("product_rating:%s:sum", productUUID)
	cacheKeyCount := fmt.Sprintf("product_rating:%s:count", productUUID)
	cacheKeyAvg := fmt.Sprintf("product_rating:%s", productUUID)

	pipe := config.RedisClient.Pipeline()
	pipe.Set(config.Ctx, cacheKeySum, total, 0)
	pipe.Set(config.Ctx, cacheKeyCount, count, 0)
	pipe.Set(config.Ctx, cacheKeyAvg, fmt.Sprintf("%.2f", avg), 0)
	_, err := pipe.Exec(config.Ctx)

	if err != nil {
		log.Printf("⚠️ Error writing stats to Redis for %s: %v", productUUID, err)
		return err
	}

	log.Printf("✅ Stats saved in Redis for %s → sum:%d count:%d avg:%.2f", productUUID, total, count, avg)
	return nil
}