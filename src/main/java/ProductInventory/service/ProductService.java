package ProductInventory.service;

import java.math.BigDecimal;
import ProductInventory.repository.ProductRepository;
import ProductInventory.exception.ProductNotFoundException;
import ProductInventory.model.Product;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService
{
	private final ProductRepository repository;

	public ProductService(ProductRepository repository)
	{
		this.repository = repository;
	}

	public List<Product> getAllProducts2()
	{
		return repository.findAll();
	}
	public Page<Product> getProducts(Pageable pageable) {
		return repository.findAll(pageable);
	}

	public Optional<Product> getProductById(Long id)
	{
		return repository.findById(id);
	}

	public Product addProduct(Product product)
	{
		validate(product);
		return repository.save(product);
	}
	public List<Product> addProducts(List<Product> products)
	{
		if(products==null || products.size()==0)
			throw new IllegalArgumentException("Null List");
		for(Product p: products)
			validate(p);
		return repository.saveAll(products);
	}
	public void deleteProduct(Long id)
	{
		if(!repository.existsById(id))
		{
			throw new ProductNotFoundException(id);
		}
		repository.deleteById(id);
	}

	public Product updateProductPrice(Long id, BigDecimal newPrice)
	{
		if(newPrice == null || newPrice.compareTo(BigDecimal.ZERO)<=0)
			throw new IllegalArgumentException("Price must be greater than 0");

		Product existing = repository.findById(id)
        .orElseThrow(() -> new ProductNotFoundException(id));


		existing.setPrice(newPrice);

		return repository.save(existing);
	}

	public Product updateProduct(Long id, Product updatedProduct) {

		validate(updatedProduct);
	    Product existing = repository.findById(id)
	            .orElseThrow(() -> new ProductNotFoundException(id));

	    existing.setName(updatedProduct.getName());
		existing.setCategory(updatedProduct.getCategory());
	    existing.setPrice(updatedProduct.getPrice());

	    return repository.save(existing);
	}

	public Page<Product> getProductsByCategory(String category, Pageable pageable)
	{
		return repository.findByCategory(category, pageable);
	}
	public Page<Product> getProductsContainingName(String name, Pageable pageable)
	{
		return repository.findByNameContainingIgnoreCase(name, pageable);
	}
	public Page<Product> getProductsAbovePrice(BigDecimal price, Pageable pageable)
	{
		return repository.findProductsAbovePrice(price, pageable);
	}	

	private void validate(Product product)
	{
		if(product == null)
			throw new IllegalArgumentException("null object");
		if(product.getName()==null || product.getName().isBlank())
			throw new IllegalArgumentException("empty name!");
		if(product.getCategory()==null || product.getCategory().isBlank())
			throw new IllegalArgumentException("empty Category!");
		if(product.getPrice()== null || product.getPrice().compareTo(BigDecimal.ZERO)<=0)
			throw new IllegalArgumentException("Not valid price");
	} 

}