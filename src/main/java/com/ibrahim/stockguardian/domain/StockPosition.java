package com.ibrahim.stockguardian.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.UUID;
@Entity
@Table(name="stock_position", indexes=@Index(name="idx_stock_position_status", columnList="status"))
public class StockPosition {
 @Id @GeneratedValue private UUID id;
 @Column(nullable=false,length=15) private String ticker;
 @Column(nullable=false,length=3) private String currency;
 @Column(nullable=false,precision=20,scale=8) private BigDecimal quantity;
 @Column(name="average_purchase_price",nullable=false,precision=20,scale=8) private BigDecimal averagePurchasePrice;
 @Column(name="target_profit_pct",nullable=false,precision=10,scale=4) private BigDecimal targetProfitPct;
 @Column(name="target_price",nullable=false,precision=20,scale=8) private BigDecimal targetPrice;
 @Column(name="purchase_date",nullable=false) private LocalDate purchaseDate;
 @Column(name="monitoring_start",nullable=false) private LocalDate monitoringStart;
 @Column(name="monitoring_end",nullable=false) private LocalDate monitoringEnd;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private PositionStatus status;
 @Column(name="created_at",nullable=false) private OffsetDateTime createdAt;
 @Column(name="updated_at",nullable=false) private OffsetDateTime updatedAt;
 protected StockPosition() {}
 public StockPosition(String ticker,String currency,BigDecimal quantity,BigDecimal price,BigDecimal pct,BigDecimal target,LocalDate purchase,LocalDate start,LocalDate end) {
  this.ticker=ticker; this.currency=currency; this.quantity=quantity; this.averagePurchasePrice=price;
  this.targetProfitPct=pct; this.targetPrice=target; this.purchaseDate=purchase; this.monitoringStart=start;
  this.monitoringEnd=end; this.status=PositionStatus.ACTIVE; this.createdAt=OffsetDateTime.now(ZoneOffset.UTC); this.updatedAt=createdAt;
 }
 @PreUpdate void touch(){updatedAt=OffsetDateTime.now(ZoneOffset.UTC);}
 public void update(String ticker,String currency,BigDecimal quantity,BigDecimal price,BigDecimal pct,BigDecimal target,LocalDate purchase,LocalDate start,LocalDate end){
  this.ticker=ticker; this.currency=currency; this.quantity=quantity; this.averagePurchasePrice=price; this.targetProfitPct=pct;
  this.targetPrice=target; this.purchaseDate=purchase; this.monitoringStart=start; this.monitoringEnd=end;
 }
 public void setStatus(PositionStatus status){this.status=status;}
 public UUID getId(){return id;} public String getTicker(){return ticker;} public String getCurrency(){return currency;}
 public BigDecimal getQuantity(){return quantity;} public BigDecimal getAveragePurchasePrice(){return averagePurchasePrice;}
 public BigDecimal getTargetProfitPct(){return targetProfitPct;} public BigDecimal getTargetPrice(){return targetPrice;}
 public LocalDate getPurchaseDate(){return purchaseDate;} public LocalDate getMonitoringStart(){return monitoringStart;}
 public LocalDate getMonitoringEnd(){return monitoringEnd;} public PositionStatus getStatus(){return status;}
 public OffsetDateTime getCreatedAt(){return createdAt;} public OffsetDateTime getUpdatedAt(){return updatedAt;}
}