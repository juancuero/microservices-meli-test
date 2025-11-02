package controllers

import (
	"ms-product-ratings/services"
	"net/http"

	"github.com/gin-gonic/gin"
	"github.com/google/uuid"
)

type CreateRatingInput struct {
	ProductUUID string `json:"product_uuid" binding:"required"`
	Score       int    `json:"score" binding:"required,min=1,max=5"`
	Comment     string `json:"comment"`
}

func CreateRating(c *gin.Context) {
	var input CreateRatingInput
	if err := c.ShouldBindJSON(&input); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}

	productUUID, err := uuid.Parse(input.ProductUUID)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "Invalid product_uuid"})
		return
	}

	rating, avg, err := services.CreateRating(productUUID, input.Score, input.Comment)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": "Error saving rating"})
		return
	}

	c.JSON(http.StatusCreated, gin.H{
		"id":           rating.ID,
		"product_uuid": rating.ProductUUID,
		"score":        rating.Score,
		"comment":      rating.Comment,
		"avg":          avg,
	})
}
