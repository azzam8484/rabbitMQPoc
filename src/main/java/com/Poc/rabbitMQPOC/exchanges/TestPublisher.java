package com.Poc.rabbitMQPOC.exchanges;

import com.Poc.rabbitMQPOC.basicQueue.CommonConfigs;
import com.rabbitmq.client.*;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class TestPublisher {
    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.newConnection(CommonConfigs.AMQP_URL);
        Channel channel = connection.createChannel();

        String message = "Turn on home appliances";

        channel.basicPublish("my-direct-exchange", "homeAppliance", null, message.getBytes());

        channel.close();
        connection.close();
    }
}