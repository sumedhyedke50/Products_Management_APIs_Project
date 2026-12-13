package springpractic.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import springpractic.entitys.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{

}
