package com.topic.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.topic.topic.Topic;

@Service
public class TopicServece {
	
	
	List<Topic> topics=new ArrayList<>(Arrays.asList(new Topic("1","core java","java fundamentals"),
			new Topic("2","advanced java","java indepeth"),
			new Topic("3","springboot","standalone applications"),
			new Topic("4","java script","scripting language")));

	public List<Topic> GetAllTopics(){
		return  topics;
//		List<Topic> topics=new ArrayList<>();
//		topicRepository.findAll()
//		.forEach(topics::add);
//		return topics;
	}

	public Topic getTopic(String id) {
		return (Topic) topics.stream().filter(t ->t.getId().equals(id)).findFirst().get();
	}
	
	public void addTopic(Topic topic) {
		topics.add(topic);
		//topicRepository.save(topic);
	}

	public void updateTopic(Topic topic, String id) {
		for(int i=0;i<topics.size();i++) {
			Topic t=topics.get(i);
				if(t.getId().equals(id)) {
					topics.set(i, topic);
					return;
				}
		}
	}
	
	public void deleteTopic(String id) {
		topics.removeIf(t ->t.getId().equals(id));
	}

}


