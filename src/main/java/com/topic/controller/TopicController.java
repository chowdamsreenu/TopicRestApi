package com.topic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.topic.service.TopicServece;
import com.topic.topic.Topic;

@RestController
@RequestMapping("/course")

public class TopicController {
	@Autowired
	public TopicServece topicService;
	
	@GetMapping("/hello") 
	public String hello() {
		return "Hello from API!"; 
		}
	
	@GetMapping("AllCourses")
	public List<Topic> GetAllTopics(){
		return topicService.GetAllTopics();
	}
	
	@GetMapping("/getTopiic/{id}")
	public Topic getTopic(@PathVariable String id) {
		return topicService.getTopic(id);
	}
	
	@PostMapping("/addTopic")
	public ResponseEntity<?> addTopic(@RequestBody Topic topic) {
		topicService.addTopic(topic);
		return ResponseEntity.ok(" new Topic is added");
	}
	
	@PutMapping("/updateTopic/{id}")
	public ResponseEntity<String> updateTopic(@RequestBody Topic topic,@PathVariable String id) {
		topicService.updateTopic(topic,id);
		return ResponseEntity.ok("resorce is updated");
	}
	
	@DeleteMapping("/deleteTopic/{id}")
	public ResponseEntity<String>  deletbyid(@PathVariable String id) {
		topicService.deleteTopic(id);
		return ResponseEntity.ok("resouce deleted!");
		
		
	}
}
