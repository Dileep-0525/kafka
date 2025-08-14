package com.dileep.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

	@KafkaListener(topics = "${kafka.topic.name}")
	public void listner(Message<String> message)  {
		//applying your application logic here to the received message 
		System.out.println("Message received from topic: " + message.getPayload());
		
	}
	
}
