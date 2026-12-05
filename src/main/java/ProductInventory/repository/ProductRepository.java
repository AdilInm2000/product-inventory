package ProductInventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ProductInventory.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>
{}