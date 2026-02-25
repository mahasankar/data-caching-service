# Data Caching Service

A high-performance, reusable Spring Boot service designed for enterprise-scale data caching. It supports pluggable caching providers, starting with **Redis**.

## Features
- **Provider Agnostic**: Easily switch between Redis, Memcached, or In-Memory caches via configuration.
- **Object-to-Object Caching**: Support for complex Java objects as both keys and values.
- **TTL Support**: Built-in Time-to-Live functionality for cache eviction.
- **RESTful API**: Standardized endpoints for cache management.
- **Dockerized**: Ready for containerized deployment.

## Prerequisites
- Java 21+
- Maven 3.8+
- Redis Server (Stable version 7.4 or 8.6 recommended)

## Quick Start

### 1. Configuration
Specify the cache provider in `src/main/resources/application.properties`:
```properties
cache.provider.type=redis
spring.data.redis.host=localhost
spring.data.redis.port=6379
```

### 2. Build and Run
```bash
mvn clean package
java -jar target/data-caching-service-v1.jar
```

### 3. API Usage
Use the provided `swagger.yaml` to test the endpoints.
- `POST /data-caching-service/v1/cache/set`: Add or update cache.
- `POST /data-caching-service/v1/cache/retrieve`: Get value by object key.
- `POST /data-caching-service/v1/cache/remove`: Delete entry.

## Running with Docker
```bash
docker build -t data-caching-service .
docker run -p 8080:8080 data-caching-service
```

## Swagger Open API Documentation URL
http://localhost:8080/swagger-ui/index.html


## License
MIT License
