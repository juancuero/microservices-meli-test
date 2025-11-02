package config

import (
	"fmt"
	"log"
	"os"

	"github.com/joho/godotenv"
)
 
type Config struct {
	Port     string
	ContextPath string
	DBUser   string
	DBPass   string
	DBHost   string
	DBPort   string
	DBName   string
	DBUrl    string
}
 
func LoadConfig() *Config { 
	err := godotenv.Load()
	if err != nil {
		log.Println("⚠️  No .env file found, loading from system environment")
	}

	cfg := &Config{
		Port:   getEnv("PORT", "8080"),
		ContextPath: getEnv("CONTEXT_PATH", "/api"),
		DBUser: getEnv("DB_USER", ""),
		DBPass: getEnv("DB_PASSWORD", ""),
		DBHost: getEnv("DB_HOST", "localhost"),
		DBPort: getEnv("DB_PORT", "5432"),
		DBName: getEnv("DB_NAME", ""),
	}
 
	cfg.DBUrl = fmt.Sprintf(
		"postgres://%s:%s@%s:%s/%s?sslmode=disable",
		cfg.DBUser, cfg.DBPass, cfg.DBHost, cfg.DBPort, cfg.DBName,
	)

	return cfg
}
 
func getEnv(key, defaultVal string) string {
	if value, exists := os.LookupEnv(key); exists {
		return value
	}
	return defaultVal
}
