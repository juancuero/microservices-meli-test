package controllers

import (
	"log"
	"net/http"
	"ms-product-ratings/services"
	"ms-product-ratings/queue"
	"github.com/google/uuid"
	"github.com/gin-gonic/gin"
)

func GetProductRating(c *gin.Context) {
	productUUID, err := uuid.Parse(c.Param("productUUID"))
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "Invalid product_uuid"})
		return
	}

	value, found := services.GetProductAverage(productUUID)
	if !found {
		select {
		case queue.RecalcQueue <- productUUID:
			log.Printf("📤 Enqueued product %s for cache rebuild", productUUID)
		default:
			log.Printf("⚠️ Queue full, skipping enqueue for %s", productUUID)
		}

		c.JSON(http.StatusOK, gin.H{"rating": nil})
		return
	}

	c.JSON(http.StatusOK, gin.H{"rating": value})
}
