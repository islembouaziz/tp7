# TP7 - Systeme distribue asynchrone JMS

Application JMS Java utilisant un broker ActiveMQ embarque.

## Classes

- `EmbededActiveMQ` : demarre le broker sur `tcp://0.0.0.0:61616`.
- `JMSProducer` : publie un `TextMessage` non persistant sur le topic `TP7.HelloTopic`.
- `JMSConsumer` : ecoute ce topic avec un `MessageListener`.

## Prerequis

- JDK 8 ou plus recent
- Maven

## Execution

1. Compiler le projet :
   ```bash
   mvn clean compile
   ```

2. Demarrer le broker :
   ```bash
   mvn compile exec:java -Dexec.mainClass=tn.fss.jms.EmbededActiveMQ
   ```

3. Dans un second terminal, demarrer le consommateur :
   ```bash
   mvn compile exec:java -Dexec.mainClass=tn.fss.jms.JMSConsumer
   ```

4. Dans un troisieme terminal, envoyer un message :
   ```bash
   mvn compile exec:java -Dexec.mainClass=tn.fss.jms.JMSProducer -Dexec.args="VotreNom"
   ```

Le consommateur doit afficher :

```text
Message received: Hello World! From: VotreNom
```
