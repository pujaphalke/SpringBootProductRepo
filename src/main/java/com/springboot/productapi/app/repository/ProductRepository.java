package com.springboot.productapi.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.productapi.app.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

}
