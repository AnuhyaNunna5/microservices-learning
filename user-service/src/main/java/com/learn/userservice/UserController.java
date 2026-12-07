package com.learn.userservice;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@GetMapping("/users/{id}")
	public Map<String, Object> getUserById(@PathVariable int id) {
		Map<String, Object> user = new HashMap<>();
		user.put("id", id);
		user.put("name", "Ravi");
		user.put("city", "Hyderabad");
		return user;
	}
}
