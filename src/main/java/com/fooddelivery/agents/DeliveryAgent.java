package com.fooddelivery.agents;

import com.fooddelivery.model.Location;
import com.fooddelivery.model.Order;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;
import jade.lang.acl.UnreadableException;

import java.util.Random;
import java.util.logging.Logger;

public class DeliveryAgent extends Agent {
    private static final Logger logger = Logger.getLogger(DeliveryAgent.class.getName());
    private final Random random = new Random();
    private Location currentLocation;
    private Order currentOrder;
    private boolean isAvailable = true;

    @Override
    protected void setup() {
        // Initialize delivery agent location
        currentLocation = new Location(
            45.02 + random.nextDouble() * 0.06,  // Latitude around 45.02
            25.02 + random.nextDouble() * 0.06,  // Longitude around 25.02
            "Delivery Agent " + getLocalName() + " Location"
        );

        // Add behavior for handling new orders
        addBehaviour(new OrderHandlingBehaviour());
    }

    private class OrderHandlingBehaviour extends CyclicBehaviour {
        @Override
        public void action() {
            MessageTemplate template = MessageTemplate.MatchPerformative(ACLMessage.REQUEST);
            ACLMessage msg = receive(template);
            
            if (msg != null && isAvailable) {
                try {
                    Order order = (Order) msg.getContentObject();
                    if (msg.getContent().equals("NEW_ORDER")) {
                        // Accept the order
                        currentOrder = order;
                        isAvailable = false;
                        
                        // Send confirmation to customer
                        ACLMessage reply = msg.createReply();
                        reply.setPerformative(ACLMessage.CONFIRM);
                        reply.setContent("ORDER_ACCEPTED");
                        send(reply);
                        
                        // Start delivery process
                        addBehaviour(new DeliveryProcessBehaviour());
                        
                        logger.info("Delivery agent " + getLocalName() + " accepted order: " + order.getOrderId());
                    }
                } catch (UnreadableException e) {
                    logger.severe("Error deserializing order: " + e.getMessage());
                }
            } else {
                block();
            }
        }
    }

    private class DeliveryProcessBehaviour extends OneShotBehaviour {
        @Override
        public void action() {
            try {
                // Simulate pickup process
                logger.info("Delivery agent " + getLocalName() + " heading to restaurant for order: " + 
                          currentOrder.getOrderId());
                Thread.sleep(2000); // Simulate travel time
                
                currentOrder.setStatus(Order.OrderStatus.PICKED_UP);
                notifyCustomer();
                
                // Simulate delivery process
                logger.info("Delivery agent " + getLocalName() + " delivering order: " + 
                          currentOrder.getOrderId());
                Thread.sleep(3000); // Simulate delivery time
                
                currentOrder.setStatus(Order.OrderStatus.DELIVERED);
                notifyCustomer();
                
                // Reset agent state
                currentOrder = null;
                isAvailable = true;
                
                logger.info("Delivery agent " + getLocalName() + " completed delivery and is now available");
                
            } catch (InterruptedException e) {
                logger.severe("Delivery process interrupted: " + e.getMessage());
            }
        }

        private void notifyCustomer() {
            ACLMessage statusUpdate = new ACLMessage(ACLMessage.INFORM);
            try {
                statusUpdate.setContentObject(currentOrder);
                statusUpdate.addReceiver(getAID(currentOrder.getCustomerId()));
                send(statusUpdate);
            } catch (Exception e) {
                logger.severe("Error sending status update: " + e.getMessage());
            }
        }
    }
} 