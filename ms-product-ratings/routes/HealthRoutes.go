package routes

import (
	"ms-product-ratings/controllers"

	"github.com/gin-gonic/gin"
)

func RegisterHealthRoutes(r *gin.RouterGroup) {
	r.GET("/health", controllers.HealthCheck)
	r.GET("/ready", controllers.ReadyCheck)
}
