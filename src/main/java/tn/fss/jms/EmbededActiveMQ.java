package tn.fss.jms;

import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {
    public static final String BROKER_URL = "tcp://0.0.0.0:61616";

    public static void main(String[] args) throws Exception {
        BrokerService broker = new BrokerService();
        broker.setBrokerName("TP7EmbeddedBroker");
        broker.setUseJmx(false);
        broker.setPersistent(false);
        broker.addConnector(BROKER_URL);
        broker.start();

        System.out.println("ActiveMQ broker started on tcp://localhost:61616");
        System.out.println("Press Ctrl+C to stop the broker.");

        Thread.currentThread().join();
    }
}
