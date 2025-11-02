package main

import (
	"log"
	"ms-product-ratings/config"
	"ms-product-ratings/models"
	"ms-product-ratings/routes"
	"ms-product-ratings/workers"
	"github.com/gin-gonic/gin"
)

var cfg *config.Config  

 
func init() { 
	cfg = config.LoadConfig()
 
	config.ConnectDB(cfg.DBUrl)

	config.ConnectRedis()
 
	if err := config.DB.AutoMigrate(&models.Rating{}); err != nil {
		log.Fatalf("❌ Migration failed: %v", err)
	}
}

func main() {

	workers.StartCacheWorker()
	r := gin.Default()
 
	routes.SetupRoutes(r, cfg)

	log.Printf("🚀 App running on http://localhost:%s%s", cfg.Port, cfg.ContextPath)
	r.Run(":" + cfg.Port)
}
