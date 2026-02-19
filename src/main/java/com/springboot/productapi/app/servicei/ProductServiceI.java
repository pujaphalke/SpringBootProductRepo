package com.springboot.productapi.app.servicei;

import java.util.List;

import com.springboot.productapi.app.model.Product;

public interface ProductServiceI {

	public void saveProduct(Product pr);

	public List<Product> getAllProducts();

	public Product getbyId(int id);

	public void deleteProduct(int id);

	public Product updateProduct(Product p);
}
