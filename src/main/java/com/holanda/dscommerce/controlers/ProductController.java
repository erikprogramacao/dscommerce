package com.holanda.dscommerce.controlers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.holanda.dscommerce.entities.Product;
import com.holanda.dscommerce.repositories.ProductRepository;

@RestController
@RequestMapping(value = "/products")
public class ProductController {
	
	@Autowired
	private ProductRepository repository;
	
	@GetMapping
	public String test() {
		Optional<Product> result = repository.findById(1L);
		Product product = result.get();
		return product.getName();
	}
}
