package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.model.Product;
import com.nit.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository repo;

	public Product addProduct(Product prod) {
		Product save = repo.save(prod);
		return save;
	}

	public List<Product> getAllProducts() {
		
		if(repo.count() != 0) {
		return repo.findAll();
		}
		throw new IllegalArgumentException("Record does  not exit in the table ");
	}

	public Product getProductById(Integer Id) {
		if (repo.existsById(Id)) {
			Optional<Product> byId = repo.findById(Id);
			return byId.get();
		}

		throw new IllegalArgumentException("id is not found");

	}

	public Product updateProduct(Integer id, Product prod) {

		if (repo.existsById(id)) {
			Optional<Product> byId = repo.findById(id);

			Product product = byId.get();
			product.setPrice(prod.getPrice());
			product.setProductName(prod.getProductName());
			product.setQuantity(prod.getQuantity());

			return product;
		}

		throw new IllegalArgumentException("id is not found");
	}

	public String deleteProduct(Integer id) {

		if (repo.existsById(id)) {
			repo.deleteById(id);
			return "id is deleted Successfully";
		}

		return "id is not found";
	}

}
