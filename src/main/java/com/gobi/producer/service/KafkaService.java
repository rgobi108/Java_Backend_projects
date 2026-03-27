package com.gobi.producer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.gobi.producer.model.Course;

@Service
public class KafkaService {
	
	@Autowired
     private KafkaTemplate<String,Course> kafkaTemplate;
	
     
	
	public String sendMessage(Course course) {
		kafkaTemplate.send("gobi","course",course);
    	 return "Course message sent to  Kakfa server";
     }





}
