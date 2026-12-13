package springpractic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springpractic.entitys.Product;
import springpractic.service.ProductService;

@RestController
@RequestMapping("/products")
public class HomeController {

	@Autowired
	private ProductService service;

	@GetMapping
	public ResponseEntity<List<Product>> getAllProducts() {
		List<Product> pro = service.getAllProducts();

		return ResponseEntity.ok(pro);

	}

	@GetMapping("/{id}")
	public ResponseEntity getById(@PathVariable int id) {
		Product p = service.getById(id);

		return ResponseEntity.ok(p);
	}

	@PostMapping
	public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
		Product p = service.saveProduct(product);

		return ResponseEntity.ok(p);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product pro) {

		Product p = service.updateProduct(pro);

		return ResponseEntity.status(HttpStatus.CREATED).body(p);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deleteProduct(@PathVariable int id) {
		service.deleteProduct(id);
	return 	ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

}
