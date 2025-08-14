package com.dileep.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	
	@Value("${kakfa.topic.name}")
	private String topicName;
	
	public String sendMessage(String message) {
		kafkaTemplate.send(topicName, message);
		return "Message Published Successfully to topic: " + topicName;
	}
}
