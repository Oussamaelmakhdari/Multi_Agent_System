package com.fooddelivery.agents;

import com.fooddelivery.model.Location;
import com.fooddelivery.model.Order;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;
import jade.lang.acl.UnreadableException;

import java.util.Random;
import java.util.logging.Logger;

public class CustomerAgent extends Agent {
    private static final Logger logger = Logger.getLogger(CustomerAgent.class.getName());
    private final Random random = new Random();
    private Location currentLocation;
    private Order currentOrder;

    @Override
    protected void setup() {
        // Initialize customer location (random for simulation)
        currentLocation = new Location(
            45.0 + random.nextDouble() * 0.1,  // Latitude around 45.0
            25.0 + random.nextDouble() * 0.1,  // Longitude around 25.0
            "Customer Location " + getLocalName()
        );

        // Add behavior for handling order status updates
        addBehaviour(new OrderStatusBehaviour());
        
        // Simulate placing an order after a random delay
        addBehaviour(new PlaceOrderBehaviour());
    }

    private class PlaceOrderBehaviour extends CyclicBehaviour {
        private boolean orderPlaced = false;

        @Override
        public void action() {
            if (!orderPlaced) {
                // Simulate random delay before placing order
                block(5000 + random.nextInt(5000));
                
                // Create a new order
                Location restaurantLocation = new Location(
                    45.05 + random.nextDouble() * 0.05,
                    25.05 + random.nextDouble() * 0.05,
                    "Restaurant Location"
                );
                
                currentOrder = new Order(getLocalName(), "restaurant1", restaurantLocation, currentLocation);
                currentOrder.addItem("Pizza", 15.99, 1);
                currentOrder.addItem("Coke", 2.99, 2);

                // Send order to delivery agent
                ACLMessage orderMsg = new ACLMessage(ACLMessage.REQUEST);
                orderMsg.setContent("NEW_ORDER");
                try {
                    orderMsg.setContentObject(currentOrder);
                } catch (Exception e) {
                    logger.severe("Error serializing order: " + e.getMessage());
                }
                
                // Find a delivery agent
                orderMsg.addReceiver(getAID("delivery1"));
                send(orderMsg);
                
                logger.info("Customer " + getLocalName() + " placed order: " + currentOrder.getOrderId());
                orderPlaced = true;
            } else {
                block();
            }
        }
    }

    private class OrderStatusBehaviour extends CyclicBehaviour {
        @Override
        public void action() {
            MessageTemplate template = MessageTemplate.MatchPerformative(ACLMessage.INFORM);
            ACLMessage msg = receive(template);
            
            if (msg != null) {
                try {
                    Order updatedOrder = (Order) msg.getContentObject();
                    logger.info("Customer " + getLocalName() + " received order update: " + 
                              updatedOrder.getOrderId() + " - Status: " + updatedOrder.getStatus());
                    
                    if (updatedOrder.getStatus() == Order.OrderStatus.DELIVERED) {
                        logger.info("Order " + updatedOrder.getOrderId() + " has been delivered!");
                        // In a real system, you might want to do something here
                    }
                } catch (UnreadableException e) {
                    logger.severe("Error deserializing order update: " + e.getMessage());
                }
            } else {
                block();
            }
        }
    }
} 