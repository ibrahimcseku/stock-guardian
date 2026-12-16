package com.ibrahim.stockguardian.service;
import com.ibrahim.stockguardian.domain.StockPosition;
import org.springframework.stereotype.Service;
import java.math.*;
@Service
public class PositionCalculationService {
 private static final int SCALE=4;
 public BigDecimal calculateTargetPrice(BigDecimal price,BigDecimal pct){
  return price.multiply(BigDecimal.ONE.add(pct.divide(BigDecimal.valueOf(100),10,RoundingMode.HALF_UP))).setScale(SCALE,RoundingMode.HALF_UP);
 }
 public BigDecimal calculateInvestedAmount(BigDecimal price,BigDecimal quantity){return price.multiply(quantity).setScale(SCALE,RoundingMode.HALF_UP);}
 public BigDecimal calculateTargetValue(BigDecimal target,BigDecimal quantity){return target.multiply(quantity).setScale(SCALE,RoundingMode.HALF_UP);}
 public BigDecimal calculateTargetProfitAmount(StockPosition p){
  return calculateTargetValue(p.getTargetPrice(),p.getQuantity()).subtract(calculateInvestedAmount(p.getAveragePurchasePrice(),p.getQuantity())).setScale(SCALE,RoundingMode.HALF_UP);
 }
}