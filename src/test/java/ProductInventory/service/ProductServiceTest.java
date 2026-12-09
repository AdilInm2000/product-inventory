package ProductInventory.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import ProductInventory.exception.ProductNotFoundException;
import ProductInventory.model.Product;
import ProductInventory.repository.ProductRepository;
import jakarta.validation.constraints.AssertFalse;

@ExtendWith(MockitoExtension.class) 
public class ProductServiceTest
{	
	@Mock
	private ProductRepository repository;
	@InjectMocks
	private ProductService service;

	@Test
	void addProductSuccessfully()
	{
		Product p = new Product(1L, "Tesrt-Product", "test-Category",
								 new BigDecimal("99.99"));
		//fake product saved to db and return product
		when(repository.save(p)).thenReturn(p);

		//check if returned product equals product sent
		//which means porductservice add logic has no erros
		Product addedProduct = service.addProduct(p);

		assertEquals(p.getId(), addedProduct.getId());
	}
	@Test
	void getProductById_shouldReturnProductWhenFound() {

	    // Arrange: create a product that the mock repository will return.
	    Product product = new Product(
	        1L,
	        "Laptop",
	        "Electronics",
	        new BigDecimal("999.99")
	    );

	    // Tell the mock what to return when findById(1L) is called.
	    when(repository.findById(1L)).thenReturn(Optional.of(product));

	    // Act: call the service method we want to test.
	    Optional<Product> result = service.getProductById(1L);

	    // Verify that the service called findById() with ID 1.
	    verify(repository).findById(1L);

	    // Assert: verify that the returned product has the expected ID.
	    assertEquals(1L, result.get().getId());
	}
	@Test
	void getProductById_shouldReturnEmptyWhenProductNotFound()
	{
		when(repository.findById(999L)).thenReturn(Optional.empty());

	    Optional<Product> result = service.getProductById(999L);

	    // Verify that the service called findById() with ID 1.
	    verify(repository).findById(999L);

	    assertTrue(result.isEmpty());
	}
	@Test
	void deleteProduct_shouldDeleteWhenProductExists()
	{
		when(repository.existsById(1L)).thenReturn(true);

		service.deleteProduct(1L);

		verify(repository).existsById(1L);
		verify(repository).deleteById(1L);
	}
	@Test
	void deleteProduct_shouldThrowExceptionWhenProductDoesNotExist()
	{
		when(repository.existsById(999L)).thenReturn(false);

		assertThrows(ProductNotFoundException.class, () -> service.deleteProduct(999L));

		verify(repository).existsById(999L);
	}
	@Test
	void updateProductPriceSuccessfully()
	{
		ArgumentCaptor<Product> captor = ArgumentCaptor.forClass(Product.class);

		Product product = new Product(
		    1L,
		    "Laptop",
		    "Electronics",
		    new BigDecimal("999.99")
		);

		// Tell the mock what to return when findById(1L) is called.
		when(repository.findById(1L)).thenReturn(Optional.of(product));
		when(repository.save(product)).thenReturn(product);

		Product edited = service.updateProductPrice(1L, new BigDecimal("1200.00"));
		assertEquals(new BigDecimal("1200.00"), edited.getPrice());
		verify(repository).save(captor.capture());
		Product savedProduct = captor.getValue();

		assertEquals(new BigDecimal("1200.00"), savedProduct.getPrice());
	}
	@Test
	void updateProductPrice_shouldThrowExceptionWhenPriceIsZero()
	{
		assertThrows(IllegalArgumentException.class,
					 ()-> service.updateProductPrice(1L, BigDecimal.ZERO));

		verifyNoInteractions(repository);
	}
	@Test
	void updateProductPrice_shouldThrowExceptionWhenPriceIsNegative()
	{
		assertThrows(IllegalArgumentException.class,
					 ()-> service.updateProductPrice(1L, new BigDecimal("-999.99")));

		verifyNoInteractions(repository);
	}
	@Test
	void updateProductPrice_shouldThrowExceptionWhenPriceIsNull()
	{
		assertThrows(IllegalArgumentException.class,
					 ()-> service.updateProductPrice(1L, null));

		verifyNoInteractions(repository);
	}
}
