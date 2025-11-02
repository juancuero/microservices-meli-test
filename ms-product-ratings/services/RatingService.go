package services

import (
	"log"
	"fmt"
	"ms-product-ratings/config"
	"ms-product-ratings/models"

	"github.com/google/uuid"
)

type ProductRating struct {
	ProductUUID string  `json:"product_uuid"`
	Rating      float64 `json:"rating"`
}
 
func CreateRating(productUUID uuid.UUID, score int, comment string) (*models.Rating, float64, error) {
	rating := models.Rating{
		ID:          uuid.New(),
		ProductUUID: productUUID,
		UserUUID:    uuid.New(),
		Score:       score,
		Comment:     comment,
	}
 
	if err := config.DB.Create(&rating).Error; err != nil {
		return nil, 0, err
	}
 
	newAvg, err := UpdateProductAverage(productUUID, score)
	return &rating, newAvg, err
}


func GetProductStats(productUUID uuid.UUID) (total int64, count int64, avg float64, err error) {
	type result struct {
		Total int64
		Count int64
		Avg   float64
	}

	var r result

	err = config.DB.Model(&models.Rating{}).
		Where("product_uuid = ?", productUUID).
		Select("COALESCE(SUM(score),0) as total, COUNT(*) as count, COALESCE(AVG(score),0) as avg").
		Scan(&r).Error

	if err != nil {
		log.Printf("❌ Error getting product stats for %s: %v", productUUID, err)
		return 0, 0, 0, err
	}

	return r.Total, r.Count, r.Avg, nil
}

func RecalculateAndCacheProductStats(productUUID uuid.UUID) (total int64, count int64, avg float64, err error) { 
	total, count, avg, err = GetProductStats(productUUID)
	if err != nil {
		return 0, 0, 0, err
	}
 
	if err := SaveProductStatsToCache(productUUID, total, count, avg); err != nil {
		log.Printf("⚠️ Error saving recalculated stats to Redis for %s: %v", productUUID, err)
	}

	return total, count, avg, nil
}

func GetBulkProductAverages(productUUIDs []string) ([]ProductRating, error) {
	results := make([]ProductRating, 0)

	if len(productUUIDs) == 0 {
		return results, nil
	}
 
	keys := make([]string, len(productUUIDs))
	for i, id := range productUUIDs {
		keys[i] = fmt.Sprintf("product_rating:%s", id)
	}
 
	values, err := config.RedisClient.MGet(config.Ctx, keys...).Result()
	if err != nil {
		log.Printf("⚠️ Error fetching from Redis: %v", err)
		return nil, err
	}
 
	for i, v := range values {
		var avg float64
		if v != nil {
			fmt.Sscanf(v.(string), "%f", &avg)
		}
		results = append(results, ProductRating{
			ProductUUID: productUUIDs[i],
			Rating:      avg,
		})
	}

	return results, nil
}
