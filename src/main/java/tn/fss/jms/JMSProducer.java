package tn.fss.jms;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSProducer {
    public static final String BROKER_URL = "tcp://localhost:61616";
    public static final String TOPIC_NAME = "TP7.HelloTopic";

    public static void main(String[] args) throws Exception {
        String senderName = args.length > 0 ? args[0] : "NomDeLExpéditeur";

        ConnectionFactory connectionFactory = new ActiveMQConnectionFactory(BROKER_URL);
        Connection connection = connectionFactory.createConnection();
        connection.start();

        Session session = null;
        try {
            session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);
            Topic topic = session.createTopic(TOPIC_NAME);

            MessageProducer producer = session.createProducer(topic);
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

            TextMessage message = session.createTextMessage(
                    "Hello World! From: " + senderName);
            producer.send(message);
            session.commit();

            System.out.println("Message published to topic " + TOPIC_NAME + ": " + message.getText());
        } catch (Exception e) {
            if (session != null) {
                session.rollback();
            }
            throw e;
        } finally {
            if (session != null) {
                session.close();
            }
            connection.close();
        }
    }
}
