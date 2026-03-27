package com.gobi.producer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.gobi.producer.model.Course;

@Service
public class KafkaService {

    private Course latestMessage;

    @KafkaListener(topics = "gobi", groupId = "telusko-group")
    public void consume(Course course) {
        System.out.println("Received: " + course);
        this.latestMessage = course;
    }

    public Course getMessage() {
        return latestMessage;
    }
}