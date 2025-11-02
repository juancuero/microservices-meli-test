package workers

import (
	"log"
	"ms-product-ratings/services"
	"ms-product-ratings/queue"
	"time" 
)
 
func StartCacheWorker() {
	go func() {
		for productUUID := range queue.RecalcQueue {
			log.Printf("🧩 [Worker] Recalculating cache for %s ...", productUUID)
			start := time.Now()

			_, _, _, err := services.RecalculateAndCacheProductStats(productUUID)
			if err != nil {
				log.Printf("❌ [Worker] Error recalculating %s: %v", productUUID, err)
			} else {
				log.Printf("✅ [Worker] Done %s (took %v)", productUUID, time.Since(start))
			}
		}
	}()
	log.Println("🚀 Cache worker started in background")
}
