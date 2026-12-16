package com.ibrahim.stockguardian.repository;
import com.ibrahim.stockguardian.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface StockPositionRepository extends JpaRepository<StockPosition,UUID> {
 List<StockPosition> findAllByStatusOrderByCreatedAtDesc(PositionStatus status);
}