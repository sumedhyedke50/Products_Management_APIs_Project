package springpractic.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springpractic.entitys.Product;
import springpractic.exception.ResourceNotFoundException;
import springpractic.repo.ProductRepo;

@Service
public class ProductService {

	private ProductRepo productRepo;

	public ProductService(ProductRepo productRepo) {
		this.productRepo = productRepo;
	}

	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}

	public Product getById(int id) {

		return productRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException
						("product not found with this id : " + id));

	}

	public Product saveProduct(Product product) {
		return productRepo.save(product);
	}

	public Product updateProduct(Product pro) {
		return productRepo.save(pro);
	}

	public void deleteProduct(int id) {
		productRepo.deleteById(id);
	}

}
