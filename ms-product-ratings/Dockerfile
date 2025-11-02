# ---- Etapa 1: build ----
FROM golang:1.25 AS builder

WORKDIR /app

# Copiamos dependencias primero para cache
COPY go.mod go.sum ./
RUN go mod download

# Copiamos todo el código
COPY . .

# Compilamos el binario
RUN CGO_ENABLED=0 GOOS=linux go build -o ms-product-ratings main.go

# ---- Etapa 2: runtime ----
FROM alpine:3.20

WORKDIR /app

# Copiamos el binario
COPY --from=builder /app/ms-product-ratings .

# Exponemos el puerto de la app
EXPOSE 8083

# Comando de inicio
CMD ["./ms-product-ratings"]
