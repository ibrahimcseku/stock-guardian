package com.ibrahim.stockguardian.dto;
import com.ibrahim.stockguardian.domain.PositionStatus;
import java.math.BigDecimal;
import java.time.*;
import java.util.UUID;
public record PositionResponse(UUID id,String ticker,String currency,BigDecimal quantity,BigDecimal averagePurchasePrice,
 BigDecimal targetProfitPct,BigDecimal targetPrice,BigDecimal investedAmount,LocalDate purchaseDate,
 LocalDate monitoringStart,LocalDate monitoringEnd,PositionStatus status,OffsetDateTime createdAt,OffsetDateTime updatedAt) {}