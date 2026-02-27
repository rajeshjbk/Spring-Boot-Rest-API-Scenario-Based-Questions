package com.raj.service;

import java.util.List;

import com.raj.entity.Product;

public interface IProductService {

	public String addProduct(Product product);
	
	public List<Product> findAllProducts();
	
	public Product findProductById(Integer id);
}
