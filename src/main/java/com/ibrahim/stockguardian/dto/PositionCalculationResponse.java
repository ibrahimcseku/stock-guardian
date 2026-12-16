package com.ibrahim.stockguardian.dto;
import java.math.BigDecimal;
import java.util.UUID;
public record PositionCalculationResponse(UUID positionId,String ticker,String currency,BigDecimal investedAmount,
 BigDecimal targetPrice,BigDecimal targetValue,BigDecimal targetProfitAmount) {}