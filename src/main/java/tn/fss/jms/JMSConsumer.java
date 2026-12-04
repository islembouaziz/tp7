package tn.fss.jms;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSConsumer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory connectionFactory =
                new ActiveMQConnectionFactory(JMSProducer.BROKER_URL);

        Connection connection = connectionFactory.createConnection();
        Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        Topic topic = session.createTopic(JMSProducer.TOPIC_NAME);
        MessageConsumer consumer = session.createConsumer(topic);

        consumer.setMessageListener(message -> {
            if (message instanceof TextMessage) {
                try {
                    System.out.println("Message received: " + ((TextMessage) message).getText());
                } catch (Exception e) {
                    System.err.println("Cannot read received message: " + e.getMessage());
                }
            } else {
                System.out.println("Non-text message received: " + message);
            }
        });

        connection.start();
        System.out.println("Consumer started on topic " + JMSProducer.TOPIC_NAME);
        System.out.println("Press Ctrl+C to stop the consumer.");

        Thread.currentThread().join();
    }
}
