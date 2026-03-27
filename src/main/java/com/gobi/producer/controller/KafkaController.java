package com.gobi.producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.gobi.producer.model.Course;
import com.gobi.producer.service.KafkaService;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService service;

    @GetMapping("/get-course")
    public ResponseEntity<Course> getCourse() {
        Course response = service.getMessage();
        return ResponseEntity.ok(response);
    }
}