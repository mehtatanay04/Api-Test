package com.example.MyAPITest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/product")
public class MyController {

	@Autowired
	ProductService service;
	
	@GetMapping
	public List<Product> fetchData()
	{
		
		List<Product> products=service.showData();
		return products;
		
	}
	
	
	
	
	
}
