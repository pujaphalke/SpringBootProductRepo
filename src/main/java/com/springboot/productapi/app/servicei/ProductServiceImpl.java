package com.springboot.productapi.app.servicei;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.productapi.app.model.Product;
import com.springboot.productapi.app.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductServiceI{
	
	@Autowired
	ProductRepository pr;

	@Override
	public void saveProduct(Product product) {
	
		pr.save(product);
	}

	@Override
	public List<Product> getAllProducts() {

		return pr.findAll();
	}

	@Override
	public Product getbyId(int id) {
		
		return pr.findById(id).get();
	}

	@Override
	public void deleteProduct(int id) {

		
		 pr.deleteById(id);
	}

	@Override
	public Product updateProduct(Product p) {
		
		return pr.save(p);
	}

	
}
