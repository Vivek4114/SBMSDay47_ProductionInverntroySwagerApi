package com.nit.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Product;
import com.nit.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	ProductService service;

	@PostMapping("/addProduct")
	public ResponseEntity<Product> addProducts(@RequestBody Product prod) {
		Product product = service.addProduct(prod);
		return new ResponseEntity<Product>(product, HttpStatus.OK);

	}

	@GetMapping("/products")
	public  ResponseEntity<List<Product>> getAllProducts() {
		List<Product> allProducts = service.getAllProducts();
		return new ResponseEntity< List<Product>>(allProducts, HttpStatus.OK);
		
	}

	@GetMapping("/product/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable  Integer Id) {
		 Product productById = service.getProductById(Id);
		 
		 return new ResponseEntity<Product>(productById, HttpStatus.OK);

	}

	@PutMapping("/updateProduct/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable Integer id, @RequestBody Product prod) {
		Product updateProduct = service.updateProduct(id, prod);
		
		return new ResponseEntity<Product>(updateProduct, HttpStatus.OK);
		
	}

	@DeleteMapping("/deleteProduct/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Integer id) {
		service.deleteProduct(id);	
		return new ResponseEntity<String>("Id is deleted Successfully",HttpStatus.OK);
		 
	}

}
