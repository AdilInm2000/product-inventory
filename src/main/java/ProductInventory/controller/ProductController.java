package ProductInventory.controller;

import ProductInventory.service.ProductService;
import jakarta.validation.Valid;
import ProductInventory.dto.PageResponse;
import ProductInventory.dto.PriceUpdateRequest;
import ProductInventory.dto.ProductCreateRequest;
import ProductInventory.dto.ProductResponse;
import ProductInventory.dto.ProductUpdateRequest;
import ProductInventory.mapper.PageMapper;
import ProductInventory.mapper.ProductMapper;
import ProductInventory.model.Product;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/products")
public class ProductController
{
	private final ProductService service;
	private final ProductMapper mapper;
	private final PageMapper<ProductResponse, Product> pageMapper;
	public ProductController(ProductService service, ProductMapper mapper, PageMapper<ProductResponse, Product> pageMapper)
	{
		this.service = service;
		this.mapper = mapper;
		this.pageMapper = pageMapper;
	}
	//get all products
	/*@GetMapping
	public List<ProductResponse> products()
	{	
		return service.getAllProducts().stream()
			   .map(p -> mapper.toResponse(p))
			   .toList();
	}*/
	//create new product in db
	//requestbody takes data from body of request and covert it to object
	@PostMapping
	public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductCreateRequest request)
	{
		Product product = mapper.toEntity(request);
		Product saved = service.addProduct(product);
		URI location = URI.create("/api/products/" + saved.getId());
		return ResponseEntity.created(location).body(mapper.toResponse(saved));
	}
	//get product with id from url
	@GetMapping("/{id}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id)
	{
		return service.getProductById(id)
		       .map(p -> ResponseEntity.ok(mapper.toResponse(p)))
			   .orElse(ResponseEntity.notFound().build());
	}
	//PathVariable takes value from url and put it in variable
	//update price
	@PatchMapping("/{id}/price")
	public ResponseEntity<ProductResponse> update(@PathVariable Long id, @Valid @RequestBody PriceUpdateRequest request)
	{
		Product updatedProduct = service.updateProductPrice(id, request.price());
		return ResponseEntity.ok(mapper.toResponse(updatedProduct));
	}
	/*@PatchMapping("/{id}/price")
	public Product update(@PathVariable Long id, @RequestBody PriceUpdateRequest request)
	{
		return service.updateProductPrice(id, request.price());
	}*/
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id)
	{
		service.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProductResponse> update(@PathVariable Long id,
										  @Valid @RequestBody ProductUpdateRequest request)
	{
		Product product = mapper.toEntity(request, id);
		return ResponseEntity.ok(mapper.toResponse(service.updateProduct(id, product)));
	}

	@PostMapping("/bulk")
	public ResponseEntity<List<ProductResponse>> createProducts(
	    @Valid @RequestBody List<@Valid ProductCreateRequest> requests
	) {
	    //convert each product request from list into product
	    List<Product> products = requests.stream()
	    						 .map(r -> mapper.toEntity(r))
	    						 .toList();
	    //save the products and get back productResponse
	    List<ProductResponse> savedList = service.addProducts(products).stream()
	    						          .map(p-> mapper.toResponse(p))
	    						          .toList(); 

	    return ResponseEntity.status(HttpStatus.CREATED).body(savedList);
	}
	@GetMapping
	public PageResponse<ProductResponse> products(
							@PageableDefault (sort = "name", direction = Sort.Direction.ASC)
							Pageable pageable)
	{
		//page<product> -> page<productresponse(what i want to show)>
		Page<ProductResponse> productResponsePage = service.getProducts(pageable)
													.map(p-> mapper.toResponse(p));
		//page<productresponse> -> pagerespone(what i want to shww of metadata)<pageresponse>
		PageResponse<ProductResponse> pageResponse = new PageResponse<>(
													productResponsePage.getContent(),
													productResponsePage.getNumber(),
													productResponsePage.getSize(),
													productResponsePage.getTotalElements(),
													productResponsePage.getTotalPages()
													);
		return pageResponse;
	}
	@GetMapping("/category/{category}")
	public PageResponse<ProductResponse> getProductsByCategory(@PathVariable String category,
							@PageableDefault (sort = "name", direction = Sort.Direction.ASC)
							Pageable pageable)
	{
		return pageMapper.toPageResponse(service.getProductsByCategory(category, pageable),p -> mapper.toResponse(p));
	}
	@GetMapping("/name/{name}")
	public PageResponse<ProductResponse> getProductsContainingName(@PathVariable String name,
							@PageableDefault (sort = "name", direction = Sort.Direction.ASC)
							Pageable pageable)
	{
		return pageMapper.toPageResponse(service.getProductsContainingName(name, pageable), p -> mapper.toResponse(p)); 
	}
	@GetMapping("/above-price/{price}")
	public PageResponse<ProductResponse> getProductsAbovePrice(@PathVariable BigDecimal price,
										 @PageableDefault (sort = "name", direction = Sort.Direction.ASC)
										 Pageable pageable)
	{
		return pageMapper.toPageResponse(service.getProductsAbovePrice(price, pageable),p -> mapper.toResponse(p));		
	}

}


/*@GetMapping("/{id}")
	public Product getProductById(@PathVariable Long id)
	{
		return service.getProductById(id)
		.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Product doesn't exist"));
	}*/
	/*@PostMapping
	public Product create(@RequestBody Product product)
	{
		return service.addProduct(product);
	}*/

//reply to @RequestMapping("/api/products") + /id
	/*@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id)
	{
		service.deleteProduct(id);
	}*/
/*
@GetMapping
	public List<Product> products()
	{	
		return service.getAllProducts();
	}*/

/*@GetMapping("/{id}")
	public ResponseEntity<Product> getProductById2(@PathVariable Long id)
	{
	    return service.getProductById(id)
	            .map(product -> ResponseEntity.ok(product))
	            .orElse(ResponseEntity.notFound().build());
	}*/