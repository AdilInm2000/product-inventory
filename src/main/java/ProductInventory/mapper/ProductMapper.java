package ProductInventory.mapper;

import org.springframework.stereotype.Component;

import ProductInventory.dto.ProductCreateRequest;
import ProductInventory.dto.ProductResponse;
import ProductInventory.dto.ProductUpdateRequest;
import ProductInventory.model.Product;

@Component 
public class ProductMapper
{
	//productrequest -> product
	public Product toEntity(ProductCreateRequest request)
	{

		return new Product(request.id(), request.name(), request.category(), request.price());
	}
	public Product toEntity(ProductUpdateRequest request, Long id)
	{
		return new Product(id, request.name(), request.category(), request.price());
	}
	//product -> productrespone

	public ProductResponse toResponse(Product product)
	{
		return new ProductResponse(
					product.getId(),
					product.getName(),
					product.getCategory(),
					product.getPrice()
					);
	}
}