package ProductInventory.mapper;

import java.util.function.Function;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import ProductInventory.dto.PageResponse;

@Component
public class PageMapper<R,E>
{
	//ProductResponse = R
	//Product = E 
	//we want PageResponse<ProductResponse>
	//Page<Product> -> PageResponse<ProductResponse>
	//Page<E> 		-> PageResponse<R>
	//mapper = function -> Product -> ProductResponse = p -> mapper.toResponse(p)
	public PageResponse<R> toPageResponse(Page<E> page, Function<E, R> mapper)
	{
		Page<R> mappedPage = page.map(mapper);

		return new PageResponse<>(
								   mappedPage.getContent(),
								   mappedPage.getNumber(),
								   mappedPage.getSize(),
								   mappedPage.getTotalElements(),
								   mappedPage.getTotalPages()
								  );
	}
}




/*private PageResponse<ProductResponse> toPageResponse(Page<Product> pageProduct)
	{
		Page<ProductResponse> productResponsePage = pageProduct.map(p -> mapper.toResponse(p));

		return new PageResponse<>(
								   productResponsePage.getContent(),
								   productResponsePage.getNumber(),
								   productResponsePage.getSize(),
								   productResponsePage.getTotalElements(),
								   productResponsePage.getTotalPages()
								  );
	}*/