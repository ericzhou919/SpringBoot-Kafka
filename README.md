# Spring Boot Kafka
  
This project is a simple Spring Boot application that implements Kafka message production and consumption.

## Core Kafka Concepts: Topic, Partition, and Replication

```java
public NewTopic myTopic() {
    return TopicBuilder.name("my_topic")
            .partitions(1)
            .replicas(1)
            .build();
}
```

| Concept | Purpose | Simple Analogy |
| :--- | :--- | :--- |
| Topic | The name used by Producers to publish messages and by Consumers to subscribe for messages. | A Specialized Post Office that only handles one type of mail, for example, "Order Notifications." |
| Partition | The independent channels within a Topic. Used for parallel processing, where message order is guaranteed within each Partition, but is not guaranteed entire Topic. | The post office's multiple independent service windows. Each window processes its own letters in sequence. |
| Replication | Copies of each Partition. It provides fault tolerance and data durability to ensure messages are never lost. | If one service windows of post office fails, the backup can take over instantly. |

## Quick Start

### 1. Start Kafka and ZooKeeper Services

Why is this the First Step?

The Spring Boot application is only a Kafka Client. It requires a running Kafka Cluster to work, and Kafka itself depends on ZooKeeper for state management.

In the project's root directory, execute:

```bash
docker-compose up -d
```

#### 2. Send an API Message After Running the Program

After the application starts, it will automatically create `my_topic` and start the Consumer listener. Use the following `curl` command to send a message to the Kafka topic:

```bash
curl -X POST http://localhost:8080/kafka/send \
-H "Content-Type: application/json" \
-d 
'{'
    "id": 123,
    "message": "Hello Kafka"
}'
```

#### 3. Verify the Result

Check the program's output to verify that the producer and consumer are running correctly.
<img width="1836" height="575" alt="image" src="https://github.com/user-attachments/assets/42534e52-d3f0-4974-b87e-0cf0917e44ab" />
