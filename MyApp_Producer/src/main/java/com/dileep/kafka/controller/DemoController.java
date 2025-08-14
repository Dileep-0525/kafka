package com.dileep.kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dileep.kafka.producer.KafkaProducer;

import jakarta.annotation.PostConstruct;

@RestController
public class DemoController {

	@Autowired
	private KafkaProducer kafkaProducer;
	
	@GetMapping("/publish")
	public String pulishMessage(@RequestParam("message") String message) {
		return kafkaProducer.sendMessage(message);
	}
	
	@PostMapping("/publish")
	public String publishMessage(@RequestBody String object) {
		return kafkaProducer.sendMessage(object);
	}
	
}
