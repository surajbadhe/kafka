package com.example.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {
	
	@KafkaListener(topics = "First_Topic", groupId = "first_group")
	public void listenToTopic(String message) {
		System.out.println("Messasge Consumed from the Topic "+ message);
	}
}
