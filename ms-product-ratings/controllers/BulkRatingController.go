package controllers

import (
	"net/http"
	"ms-product-ratings/services"
	"github.com/gin-gonic/gin"
)

type BulkRatingsRequest struct {
	ProductUUIDs []string `json:"product_uuids" binding:"required"`
}

func BulkGetRatings(c *gin.Context) {
	var req BulkRatingsRequest
	if err := c.ShouldBindJSON(&req); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	ratings, err := services.GetBulkProductAverages(req.ProductUUIDs)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": "Failed to fetch ratings"})
		return
	}

	c.JSON(http.StatusOK, ratings)
}
