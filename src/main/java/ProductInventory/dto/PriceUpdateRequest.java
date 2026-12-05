package ProductInventory.dto;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PriceUpdateRequest(
    @NotNull
    @Positive
	BigDecimal price
) {}