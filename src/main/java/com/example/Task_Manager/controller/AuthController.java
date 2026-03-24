package com.example.Task_Manager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_Manager.TokenUtil;
import com.example.Task_Manager.model.User;
import com.example.Task_Manager.repository.User1;
import com.example.Task_Manager.repository.task_repo;



@RestController
@RequestMapping("/auth") 
public class AuthController {
	@Autowired
	private User1 repo;
	
	@Autowired
	private TokenUtil tokenutil;
	
	@Autowired
	private task_repo taskrepo;
	
	@PostMapping("/register")
	public String register(@RequestBody User user) {
		repo.save(user);
		return "Registered";
	}
	@PostMapping("/login")
	public String login(@RequestBody User user) {
		User dbUser=repo.findByUsername(user.getUsername());
		if(dbUser!=null && dbUser.getPassword().equals(user.getPassword())) {
			return tokenutil.generateToken(user.getUsername());
		}
		return "Invalid";
	}
	
}
