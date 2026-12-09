package ProductInventory.repository;

import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ProductInventory.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>
{
	Page<Product> findByCategory(String category, Pageable pageable);
	Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
	@Query("SELECT p FROM Product p WHERE p.price > :price")
	Page<Product> findProductsAbovePrice(@Param("price") BigDecimal price, Pageable pageable);
}