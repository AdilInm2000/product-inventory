package ProductInventory.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductCreateRequest(
	@NotNull
	Long id,
	@NotBlank
	String name,
	@NotBlank
	String category,
	@NotNull
	@Positive
	BigDecimal price)
{}