package queue

import "github.com/google/uuid"
 
var RecalcQueue = make(chan uuid.UUID, 100)
