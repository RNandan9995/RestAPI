package com.nandan.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nandan.Application;
import com.nandan.entity.User;

@RestController
public class UserRestController {

	private Map<Integer, User> map = new HashMap<>();

	@PostMapping(
			value = "/save", 
			consumes = {"application/json"}
			)
	public ResponseEntity<String> addUser(@RequestBody User user) {
		System.out.println("User :: " + user);
		map.put(user.getId(), user);
		return new ResponseEntity<String>("user saved", HttpStatus.CREATED);
	}
	
	@GetMapping("/user")
	public User getUser(@RequestParam("id") Integer id) {
		User user = map.get(id);
		return user;
		
		// or we can use
		// return map.get(userId);
	}
	
	@GetMapping(
			value = "/users/{id}", 
			produces = {"application/json"}
	)
	public User getUsers(@PathVariable("id") Integer id) {
		User user = map.get(id);
		return user;
		
		// or we can use
		// return map.get(userId);
	}

}
