package routes

import (
	"ms-product-ratings/config"

	"github.com/gin-gonic/gin"
)

func SetupRoutes(r *gin.Engine, cfg *config.Config) {
	api := r.Group(cfg.ContextPath)
	{
		RegisterHealthRoutes(api) 
		RegisterRatingRoutes(api) 
	}
}
