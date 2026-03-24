package com.example.Task_Manager.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_Manager.TokenUtil;
import com.example.Task_Manager.model.Task;
import com.example.Task_Manager.model.User;
import com.example.Task_Manager.repository.User1;
import com.example.Task_Manager.repository.task_repo;


@RestController
@RequestMapping("/tasks")
public class TaskController {
	@Autowired
	private TokenUtil tokenutil;
	
	@Autowired
	private task_repo repo;
	@Autowired
	private User1 r;
	@GetMapping("/admin")
	public Object getAllTasks(@RequestHeader("Authorization")String token) {
		String username=tokenutil.validateToken(token);
		if(username==null) {
			return "Unauthorized";
		}
		User user=r.findByUsername(username);
		if(!user.getRole().equals("ADMIN")) {
			return "Access Denied";
		}
		return repo.findAll();
	}
	
	@PostMapping
	public Object createNode(@RequestBody Task note,@RequestHeader("Authorization") String token) {
		String username=tokenutil.validateToken(token);

		if(username==null) {
			return "Unauthorized";
		}
		note.setUsername(username);
		
		System.out.println("Received token: " + token);
		return repo.save(note);
	
		
	}
	
	@GetMapping
	public Object getNotes(@RequestHeader("Authorization")String token) {
		String username=tokenutil.validateToken(token);
		if(username==null) {
			return "Unauthorized";
		}
		return repo.findByUsername(username);
	}
	
}
