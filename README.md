# Food Delivery Agent System

This project simulates a food delivery system using JADE (Java Agent DEvelopment Framework). It includes two types of agents:
- **Customer Agents**: Place food orders.
- **Delivery Agents**: Pick up and deliver orders.

## Prerequisites

- Java 11 or later
- Maven

## Setup

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd food-delivery-agents
   ```

2. **Install JADE locally:**
   - Download `jade.jar` from the [JADE download page](https://jade.tilab.com/download/jade/).
   - Place `jade.jar` in the project root.
   - Run:
     ```bash
     mvn install:install-file -Dfile=jade.jar -DgroupId=com.tilab.jade -DartifactId=jade -Dversion=4.5.0 -Dpackaging=jar
     ```

3. **Build the project:**
   ```bash
   mvn clean package
   ```

## Running the Project

Run the project using:
```bash
mvn exec:java
```

This will:
- Start the JADE platform (with GUI).
- Launch customer and delivery agents.

## Usage

- **Customer Agents**: Automatically place orders with random items.
- **Delivery Agents**: Accept orders, simulate pickup and delivery, and update order status.
- **Logs**: Check the console for agent activities and order status updates.

## Troubleshooting

- If you encounter SSL certificate issues, ensure you've installed `jade.jar` locally as described above.
- For any other issues, check the console logs for error messages.

## License

This project is licensed under the MIT License. 