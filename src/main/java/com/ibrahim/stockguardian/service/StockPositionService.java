package com.ibrahim.stockguardian.service;
import com.ibrahim.stockguardian.domain.*;
import com.ibrahim.stockguardian.dto.*;
import com.ibrahim.stockguardian.repository.StockPositionRepository;
import com.ibrahim.stockguardian.web.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
@Service @Transactional
public class StockPositionService {
 private final StockPositionRepository repo; private final PositionCalculationService calc;
 public StockPositionService(StockPositionRepository repo,PositionCalculationService calc){this.repo=repo;this.calc=calc;}
 public PositionResponse create(PositionRequest r){validateDates(r); String ticker=r.ticker().trim().toUpperCase(); String currency=r.currency().trim().toUpperCase();
  BigDecimal target=calc.calculateTargetPrice(r.averagePurchasePrice(),r.targetProfitPct());
  return response(repo.save(new StockPosition(ticker,currency,r.quantity(),r.averagePurchasePrice(),r.targetProfitPct(),target,r.purchaseDate(),r.monitoringStart(),r.monitoringEnd())));
 }
 @Transactional(readOnly=true) public List<PositionResponse> findAll(PositionStatus status){
  List<StockPosition> list=status==null?repo.findAll():repo.findAllByStatusOrderByCreatedAtDesc(status);
  return list.stream().map(this::response).toList();
 }
 @Transactional(readOnly=true) public PositionResponse findById(UUID id){return response(entity(id));}
 public PositionResponse update(UUID id,PositionRequest r){validateDates(r); StockPosition p=entity(id);
  BigDecimal target=calc.calculateTargetPrice(r.averagePurchasePrice(),r.targetProfitPct());
  p.update(r.ticker().trim().toUpperCase(),r.currency().trim().toUpperCase(),r.quantity(),r.averagePurchasePrice(),r.targetProfitPct(),target,r.purchaseDate(),r.monitoringStart(),r.monitoringEnd());
  return response(repo.save(p));
 }
 public PositionResponse changeStatus(UUID id,PositionStatus status){StockPosition p=entity(id);
  if(p.getStatus()==PositionStatus.CLOSED||p.getStatus()==PositionStatus.EXPIRED) throw new InvalidPositionException("Closed or expired positions cannot be reactivated or changed.");
  p.setStatus(status); return response(repo.save(p));
 }
 public PositionResponse close(UUID id){StockPosition p=entity(id);p.setStatus(PositionStatus.CLOSED);return response(repo.save(p));}
 @Transactional(readOnly=true) public PositionCalculationResponse calculate(UUID id){StockPosition p=entity(id);
  BigDecimal invested=calc.calculateInvestedAmount(p.getAveragePurchasePrice(),p.getQuantity());
  BigDecimal value=calc.calculateTargetValue(p.getTargetPrice(),p.getQuantity());
  return new PositionCalculationResponse(p.getId(),p.getTicker(),p.getCurrency(),invested,p.getTargetPrice(),value,calc.calculateTargetProfitAmount(p));
 }
 private StockPosition entity(UUID id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Stock position not found: "+id));}
 private void validateDates(PositionRequest r){
  if(r.monitoringEnd().isBefore(r.monitoringStart())) throw new InvalidPositionException("monitoringEnd must be on or after monitoringStart.");
  if(r.purchaseDate().isAfter(r.monitoringEnd())) throw new InvalidPositionException("purchaseDate cannot be after monitoringEnd.");
 }
 private PositionResponse response(StockPosition p){BigDecimal invested=calc.calculateInvestedAmount(p.getAveragePurchasePrice(),p.getQuantity());
  return new PositionResponse(p.getId(),p.getTicker(),p.getCurrency(),p.getQuantity(),p.getAveragePurchasePrice(),p.getTargetProfitPct(),p.getTargetPrice(),invested,p.getPurchaseDate(),p.getMonitoringStart(),p.getMonitoringEnd(),p.getStatus(),p.getCreatedAt(),p.getUpdatedAt());
 }
}