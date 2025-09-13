# Food Ordering System (Spring Boot, Java 17)

Two microservices:
- ordering-service (8082): POST /orders → calls payment-service
- payment-service  (8083): POST /payments

## NetBeans Setup
- Tools → Options → Java → Maven:
  - Maven Home: Bundled
  - Default JDK: JDK 17
  - **Uncheck**: "Prefer Maven Wrapper that comes with project"
- Open both projects and Run payment-service first, then ordering-service.

## Curl test
curl -X POST http://localhost:8082/orders -H "Content-Type: application/json" -H "Idempotency-Key: order-123-xyz" -d "{"customerId":1,"items":[{"menuItemId":1,"qty":2}],"amount":15.50}"

## Swagger
- http://localhost:8082/swagger-ui.html
- http://localhost:8083/swagger-ui.html
