package ProductInventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import jakarta.persistence.Column;

@Entity
@Table(name = "products")
public class Product
{
	@Id
	private Long id;
	private String name;
	private String category;
	@Column(precision = 10, scale = 2)
	private BigDecimal price;
	
	//costruttore vuoto obbligatorio
	protected Product() {}

	public Product(Long id, String name, String category, BigDecimal price)
	{
		this.id = id;
		this.name = name;
		this.category = category;
		this.price = price;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
}
