package com.holanda.dscommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.holanda.dscommerce.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
	
}
