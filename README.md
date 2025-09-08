# Event-Driven Order Processing System

A simplified, event-driven order processing system in Java, simulating the backend of an e-commerce platform.

## Features

- **Event-Driven Architecture**: Process various order-related events (OrderCreated, PaymentReceived, ShippingScheduled, OrderCancelled)
- **Observer Pattern**: Notify external systems when order status changes
- **JSON Event Ingestion**: Read and parse events from JSON files
- **REST API**: Complete REST endpoints for order management
- **Spring Boot**: Modern Java framework with auto-configuration

## Domain Model

### Order Class

- `orderId`: Unique order identifier
- `customerId`: Customer identifier
- `items`: List of items with quantities
- `totalAmount`: Total order amount
- `status`: Order status (PENDING, PARTIALLY_PAID, PAID, SHIPPED, CANCELLED)
- `eventHistory`: List of all events processed for this order

### Event Types

- **OrderCreatedEvent**: Creates new order with PENDING status
- **PaymentReceivedEvent**: Updates order status based on payment amount
- **ShippingScheduledEvent**: Updates order status to SHIPPED
- **OrderCancelledEvent**: Updates order status to CANCELLED

## Observer Pattern

Two observers are implemented:

- **LoggerObserver**: Logs events and status changes to console
- **AlertObserver**: Prints alerts for critical changes

## API Endpoints

- `POST /api/orders/process-event` - Process a single JSON event
- `POST /api/orders/process-file?filePath=events.txt` - Process events from file
- `GET /api/orders/{orderId}` - Get specific order details
- `GET /api/orders` - Get all orders

## Sample Events

The system includes sample events in `events.txt`:

```json
{"eventId": "e1", "timestamp": "2025-01-29T10:00:00", "eventType": "OrderCreated", "orderId": "ORD001", "customerId": "CUST001", "items": [{"itemId": "P001", "quantity": 2}], "totalAmount": 100.00}
{"eventId": "e2", "timestamp": "2025-01-29T10:30:00", "eventType": "PaymentReceived", "orderId": "ORD001", "amountPaid": 100.00}
{"eventId": "e3", "timestamp": "2025-01-29T11:00:00", "eventType": "ShippingScheduled", "orderId": "ORD001", "shippingDate": "2025-01-30T09:00:00"}
```

## How to Run

1. **Prerequisites**: Java 17+, Maven 3.6+

2. **Clone the repository**:

   ```bash
   git clone https://github.com/Ravi8264/Precize-Assigment.git
   cd Precize-Assigment
   ```

3. **Run the application**:

   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**:
   - Application runs on: `http://localhost:8081`
   - API endpoints: `http://localhost:8081/api/orders`

## Sample Output

When the application starts, it automatically processes events from `events.txt`:

```
=== Event-Driven Order Processing System Demo ===
Processing events from events.txt file...

ALERT: Sending alert for Order ORD001: Status changed to PENDING
LOG: Event OrderCreated processed for order ORD001, new status: PENDING
ALERT: Sending alert for Order ORD001: Status changed to PAID
LOG: Event PaymentReceived processed for order ORD001, new status: PAID
ALERT: Sending alert for Order ORD001: Status changed to SHIPPED
LOG: Event ShippingScheduled processed for order ORD001, new status: SHIPPED

=== Final Order Status ===
Order ORD001: SHIPPED (Total: $100.0, Events: 3)
Order ORD002: CANCELLED (Total: $250.0, Events: 3)
```

## Project Structure

```
src/main/java/com/example/demo/
├── controller/
│   └── OrderController.java          # REST API endpoints
├── events/
│   ├── Event.java                    # Base event class
│   ├── OrderCreatedEvent.java        # Order creation event
│   ├── PaymentReceivedEvent.java     # Payment event
│   ├── ShippingScheduledEvent.java   # Shipping event
│   └── OrderCancelledEvent.java      # Cancellation event
├── model/
│   ├── Order.java                    # Order domain model
│   ├── Item.java                     # Item model
│   └── OrderStatus.java              # Order status enum
├── observer/
│   ├── OrderObserver.java            # Observer interface
│   ├── LoggerObserver.java           # Logging observer
│   └── AlertObserver.java            # Alert observer
├── service/
│   └── EventProcessor.java           # Core event processing logic
└── runner/
    └── EventProcessorRunner.java     # Application startup runner
```

## Technologies Used

- **Java 17+**
- **Spring Boot 3.5.5**
- **Maven** (Dependency Management)
- **Jackson** (JSON Processing)
- **Spring Web** (REST API)

## Requirements Fulfilled

✅ **Domain Model**: Complete Order class with all required attributes  
✅ **Event Hierarchy**: Base Event class with concrete implementations  
✅ **Event Ingestion**: JSON file parsing with proper error handling  
✅ **Event Processing**: Complete business logic for all event types  
✅ **Observer Pattern**: LoggerObserver and AlertObserver implementations  
✅ **REST API**: Full CRUD operations for orders  
✅ **Error Handling**: Graceful handling of unknown event types

## Author

**Ravi** - Event-Driven Order Processing System Implementation

## License

This project is part of a technical assignment and is for demonstration purposes.
