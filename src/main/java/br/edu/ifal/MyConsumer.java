package br.edu.ifal;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.DefaultConsumer;
import com.rabbitmq.client.Envelope;

import java.io.IOException;

public class MyConsumer extends DefaultConsumer {

    public MyConsumer(Channel channel) {
        super(channel);
    }

    @Override
    public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
        String message = new String(body, "UTF-8");
        System.out.println("\n-----------------Nova Atualização no E-Mail-----------------");
        System.out.println("Assunto: Saque efetuado ma conta");
        System.out.println("Conteúdo: " + message);
        System.out.println("---------------------------------------------------------------");
    }
}
