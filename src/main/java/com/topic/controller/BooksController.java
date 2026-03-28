package com.topic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.topic.service.BooksService;
import com.topic.topic.BooksDTO;

import java.util.*;

@RestController
@RequestMapping("/books")
public class BooksController {
	@Autowired
	public BooksService booksService;
	@GetMapping("/AllBooks")
	public List<BooksDTO> AllBooks(){
		return booksService.AllBooks();
		
	}

}
