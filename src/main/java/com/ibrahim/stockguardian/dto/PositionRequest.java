package com.ibrahim.stockguardian.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record PositionRequest(
 @NotBlank @Size(max=15) @Pattern(regexp="^[A-Za-z0-9.\\-]+$") String ticker,
 @NotBlank @Pattern(regexp="^[A-Za-z]{3}$") String currency,
 @NotNull @DecimalMin("0.00000001") @Digits(integer=12,fraction=8) BigDecimal quantity,
 @NotNull @DecimalMin("0.00000001") @Digits(integer=12,fraction=8) BigDecimal averagePurchasePrice,
 @NotNull @DecimalMin("0.0") @DecimalMax("1000.0") @Digits(integer=6,fraction=4) BigDecimal targetProfitPct,
 @NotNull LocalDate purchaseDate, @NotNull LocalDate monitoringStart, @NotNull LocalDate monitoringEnd) {}