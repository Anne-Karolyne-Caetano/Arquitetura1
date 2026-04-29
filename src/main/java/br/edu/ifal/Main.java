package br.edu.ifal;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Consumer;

public class Main {
    public static void main(String[] args) {
        final String queueName = "send-email";

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setUsername("guest");
        factory.setPassword("guest");

        Connection connection;

        try {
            connection = factory.newConnection();
            Channel channel = connection.createChannel();

            Consumer consumer = new MyConsumer(channel);
            channel.basicConsume(queueName, true, consumer);

            // channel.close();
            // connection.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}