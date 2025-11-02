package models

import (
	"time"
	"github.com/google/uuid"
	"gorm.io/gorm"
)

type Rating struct {
	ID          uuid.UUID `json:"id" gorm:"type:uuid;primaryKey"`
	ProductUUID uuid.UUID `json:"product_uuid" gorm:"type:uuid;not null"`
	UserUUID    uuid.UUID `json:"user_uuid" gorm:"type:uuid;not null"`
	Score       int       `json:"score" gorm:"check:score >= 1 AND score <= 5"`
	Comment     string    `json:"comment" gorm:"type:text"`
	CreatedAt   time.Time `json:"created_at" gorm:"autoCreateTime"`
}
 
func (r *Rating) BeforeCreate(tx *gorm.DB) (err error) {
	r.ID = uuid.New()
	if r.UserUUID == uuid.Nil {
		r.UserUUID = uuid.New()  
	}
	return
}
