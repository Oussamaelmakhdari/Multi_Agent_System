package com.fooddelivery;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.StaleProxyException;

public class Main {
    public static void main(String[] args) {
        // Get the JADE runtime
        Runtime runtime = Runtime.instance();

        // Create a profile for the platform
        Profile profile = new ProfileImpl();
        profile.setParameter(Profile.MAIN_HOST, "localhost");
        profile.setParameter(Profile.MAIN_PORT, "1099");
        profile.setParameter(Profile.GUI, "true");

        // Create the main container
        AgentContainer mainContainer = runtime.createMainContainer(profile);

        try {
            // Create and start customer agents
            for (int i = 1; i <= 3; i++) {
                AgentController customerAgent = mainContainer.createNewAgent(
                    "customer" + i,
                    "com.fooddelivery.agents.CustomerAgent",
                    new Object[]{}
                );
                customerAgent.start();
            }

            // Create and start delivery agents
            for (int i = 1; i <= 2; i++) {
                AgentController deliveryAgent = mainContainer.createNewAgent(
                    "delivery" + i,
                    "com.fooddelivery.agents.DeliveryAgent",
                    new Object[]{}
                );
                deliveryAgent.start();
            }

        } catch (StaleProxyException e) {
            e.printStackTrace();
        }
    }
} 