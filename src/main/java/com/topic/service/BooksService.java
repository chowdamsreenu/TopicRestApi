package com.topic.service;
import java.util.*;

import org.springframework.stereotype.Service;

import com.topic.topic.BooksDTO;

public class BooksService {
	List<BooksDTO> books=new ArrayList<>(Arrays.asList(new BooksDTO("1", "biology", 300.0),
			new BooksDTO("2", "Maths", 500.0),
			new BooksDTO("3", "science", 600.0),
			new BooksDTO("4", "computerScience", 500.0)));
	
	public List<BooksDTO> AllBooks() {
		return books;
	}
}
