package com.learn.orderservice;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderController {
	
	@Autowired
	private RestTemplate restTemplate;

//	@GetMapping("/orders/{orderId}")
//    public Map<String, Object> getOrderDetails(@PathVariable int orderId) {
//        RestTemplate restTemplate = new RestTemplate();
//
//        // Call user-service on port 8081 (just like Postman!)
//        String userUrl = "http://localhost:8081/users/101";
//        Map<?, ?> userDetails = restTemplate.getForObject(userUrl, Map.class);
//
//        Map<String, Object> order = new HashMap<>();
//        order.put("orderId", orderId);
//        order.put("item", "Biryani");
//        order.put("amount", 350);
//        order.put("orderedBy", userDetails);
//        return order;
//    }

//	@GetMapping("/orders/{orderId}/user/{userId}")
//    public Map<String, Object> getOrderUserDetails(@PathVariable int orderId,
//    		@PathVariable int userId){
//		
//		RestTemplate rest = new RestTemplate();
//		String userUrl = "http://localhost:8081/users/{userId}";
//		
//		Map<?,?> userInfo = rest.getForObject(userUrl, Map.class, userId);
//		
//		Map<String, Object> userOrder = new HashMap<>();
//		userOrder.put("orderId", orderId);
//		userOrder.put("status", "CONFIRMED");
//		userOrder.put("user",userInfo);
//		return userOrder;
//	}
	
	@GetMapping("/orders/{orderId}/user/{userId}")
	public Map<String, Object> getUserDtls(@PathVariable int orderId,
			@PathVariable int userId){
		

		String userUrl = "http://USER-SERVICE/users/{userId}";
		Map<?,?> userData = restTemplate.getForObject(userUrl, Map.class, userId);
		Map<String, Object> userDtls = new HashMap<>();
		
		userDtls.put("orderId", orderId );
		userDtls.put("status", "CONFIRMED");
		userDtls.put("user", userData );
		
		return userDtls;
		
	}
	
	
	
	
}