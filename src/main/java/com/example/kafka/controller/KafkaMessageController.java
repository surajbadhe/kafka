package com.example.kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafka.service.Producer;

@RestController
@RequestMapping("/api")
public class KafkaMessageController {
	
	@Autowired
	Producer producer;
	
	@GetMapping("/produceMsg")
	public void getMessageFromClient(@RequestParam("message") String message) {
		producer.sendMessageToTopic(message);
	}
	@GetMapping("/hello")
	public void getMessageFromClient() {
		System.out.println("hello");
	}
}
