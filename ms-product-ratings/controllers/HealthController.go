package controllers

import (
	"net/http"
	"ms-product-ratings/config"

	"github.com/gin-gonic/gin"
)
 
func HealthCheck(c *gin.Context) {
	c.JSON(http.StatusOK, gin.H{"status": "UP"})
}
 
func ReadyCheck(c *gin.Context) {
	dbStatus := "UP"
	if sqlDB, err := config.DB.DB(); err != nil || sqlDB.Ping() != nil {
		dbStatus = "DOWN"
	}

	redisStatus := "UP"
	if err := config.RedisClient.Ping(config.Ctx).Err(); err != nil {
		redisStatus = "DOWN"
	}

	status := http.StatusOK
	if dbStatus == "DOWN" || redisStatus == "DOWN" {
		status = http.StatusServiceUnavailable
	}

	c.JSON(status, gin.H{ 
		"db":     dbStatus,
		"redis":  redisStatus,
	})
}
