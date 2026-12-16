package com.ibrahim.stockguardian.service;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;
class PositionCalculationServiceTest {
 private final PositionCalculationService service=new PositionCalculationService();
 @Test void targetPrice(){assertThat(service.calculateTargetPrice(new BigDecimal("140"),new BigDecimal("15"))).isEqualByComparingTo("161.0000");}
 @Test void investedAmount(){assertThat(service.calculateInvestedAmount(new BigDecimal("31.40"),new BigDecimal("50"))).isEqualByComparingTo("1570.0000");}
 @Test void zeroTarget(){assertThat(service.calculateTargetPrice(new BigDecimal("42.25"),BigDecimal.ZERO)).isEqualByComparingTo("42.2500");}
}