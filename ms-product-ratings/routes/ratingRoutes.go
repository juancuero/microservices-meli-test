package routes

import (
	"ms-product-ratings/controllers"

	"github.com/gin-gonic/gin"
)

func RegisterRatingRoutes(r *gin.RouterGroup) {
	r.POST("/ratings", controllers.CreateRating)
	r.GET("/ratings/:productUUID", controllers.GetProductRating)
	r.POST("/ratings/bulk", controllers.BulkGetRatings)
}
