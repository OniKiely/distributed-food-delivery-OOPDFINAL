# Smart Food Delivery System

This project is a small distributed Java application demonstrating seven design patterns:

1. Factory
2. Strategy
3. Observer
4. State
5. Adapter
6. Repository
7. Command

The application contains three Spring Boot services and one shared module:

- `order-service` — creates and tracks orders.
- `restaurant-service` — provides restaurants and menus.
- `notification-service` — receives order events and displays simulated notifications.
- `common` — contains shared event and data classes.

## Requirements

- Java 17 or later
- Maven 3.9 or later
- Docker Desktop, for RabbitMQ

## Start RabbitMQ

```bash
docker compose up -d
```

RabbitMQ management is available at `http://localhost:15672` using `guest` / `guest`.

## Build and test

```bash
mvn clean test
```

The tests use in-memory implementations and do not require RabbitMQ or the weather API.

## Build the project

The services depend on the local `common` Maven module. Build and install all modules once before starting an individual service:

```bash
mvn clean install -DskipTests
```

This places the local `common` dependency in your Maven repository. Without this step, Maven attempts to find `com.example:common:1.0.0` on Maven Central and reports that its POM is missing.

## Start the services

Open three terminal windows:

```bash
mvn -pl order-service spring-boot:run
mvn -pl restaurant-service spring-boot:run
mvn -pl notification-service spring-boot:run
```

Run the build command again whenever the `common` module changes:

```bash
mvn install -DskipTests
```

The services use these ports:

- Order Service: `8081`
- Restaurant Service: `8082`
- Notification Service: `8083`

## Example requests

View restaurants:

```bash
curl http://localhost:8082/restaurants
```

View a menu:

```bash
curl http://localhost:8082/restaurants/rest-001/menu
```

Create an order:

```bash
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "Alex Smith",
    "restaurantId": "rest-001",
    "items": [
      {
        "menuItemId": "item-001",
        "name": "Classic Burger",
        "quantity": 2,
        "price": 12.00
      }
    ],
    "deliveryType": "STANDARD",
    "deliveryLocation": "New York"
  }'
```

The order service publishes an `ORDER_PLACED` event to RabbitMQ. The restaurant and notification services consume events from their own queues.

If RabbitMQ is not running, the order service logs a warning and still returns the created order so that the REST API remains usable. Start RabbitMQ with `docker compose up -d` to enable inter-service event delivery.

## Project organization

Pattern implementations are located in folders named after their pattern, for example:

```text
order-service/src/main/java/com/example/fooddelivery/order/patterns/
├── adapter/
├── command/
├── observer/
├── repository/
├── state/
└── strategy/

notification-service/src/main/java/com/example/fooddelivery/notification/patterns/
├── factory/
└── observer/
```

Every class and interface is stored in a separate Java file.

## Important note

The Open-Meteo adapter currently uses fixed New York coordinates as a simple MVP implementation. A future version could add a geocoding adapter to convert arbitrary addresses into latitude and longitude.
