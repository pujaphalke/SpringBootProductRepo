package com.springboot.productapi.app.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.springboot.productapi.app.model.Product;
import com.springboot.productapi.app.servicei.ProductServiceI;

@CrossOrigin("*")
@RestController
@RequestMapping("/products")
public class ProductContoller {

	@Autowired
	ProductServiceI psi;
	
//	@PostMapping
//	public  ResponseEntity<Product> SaveProduct(@RequestParam("productName")String productName,
//			                              @RequestParam("productPrice")double productPrice,
//			                              @RequestParam("productCategory")String productCategory,
//			                              @RequestParam("isAvailable")boolean isAvailable,
//			                              @RequestParam("productImage")MultipartFile file ) throws IOException
//	{
//	  Product p=new	Product();
//	  p.setProductName(productName);
//	  p.setProductPrice(productPrice);
//	  p.setProductCategory(productCategory);
//	  p.setIsAvailable(isAvailable);
//	  p.setProductImage(file.getBytes());
//	  
//	  psi.saveProduct(p);
//	  return  new ResponseEntity<Product>(p,HttpStatus.CREATED);
//	}
	
	@PostMapping
	public  ResponseEntity<Product> SaveProduct(@RequestPart("data")String data,
			                                 @RequestPart("productImage")MultipartFile file )
	{
		ObjectMapper ob = new ObjectMapper();
		Product pr = new Product();	
		try {
			 pr = ob.readValue(data, Product.class);
			 pr.setProductImage(file.getBytes());
			 psi.saveProduct(pr);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return new ResponseEntity<Product>(pr, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> getAllProduct()
	{
		List<Product> list=psi.getAllProducts();
		
		return new ResponseEntity<List<Product>>(list, HttpStatus.OK);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getbyId(@PathVariable("id")int id)
	{
		Product pr= psi.getbyId(id);
		
		return new ResponseEntity<Product>(pr, HttpStatus.OK);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable("id")int id)
	{
		psi.deleteProduct(id);
		
		return new ResponseEntity<String>("data deleted", HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable("id")int id,
			                                 @RequestParam("productName")String productName,
                                             @RequestParam("productPrice")double productPrice,
                                             @RequestParam("productCategory")String productCategory,
                                             @RequestParam("isAvailable")boolean isAvailable, 
			                                 @RequestPart("productImage") MultipartFile file) throws IOException
	{
		 Product p=new	Product();
		  p.setProductName(productName);
		  p.setProductPrice(productPrice);
		  p.setProductCategory(productCategory);
		  p.setIsAvailable(isAvailable);
		  p.setProductImage(file.getBytes());
		  p.setId(id);
		  
		  psi.updateProduct(p);
				
		return new ResponseEntity<Product>(p,HttpStatus.OK);
	}
	
}
