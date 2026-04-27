package com.example.oderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class orderController {
 
	@Autowired
	RestTemplate restTemplate;
	
	@GetMapping
	public String getOrders(@RequestParam int orderid,@RequestParam int bookid) {
		String book=restTemplate.getForObject("http://localhost:1111/books/"+bookid, String.class);
		return "order id "+orderid+" order details:-> "+book;
	}
}
