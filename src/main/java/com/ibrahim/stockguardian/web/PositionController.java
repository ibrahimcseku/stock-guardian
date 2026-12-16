package com.ibrahim.stockguardian.web;
import com.ibrahim.stockguardian.domain.PositionStatus;
import com.ibrahim.stockguardian.dto.*;
import com.ibrahim.stockguardian.service.StockPositionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/v1/positions")
public class PositionController {
 private final StockPositionService service;
 public PositionController(StockPositionService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public PositionResponse create(@Valid @RequestBody PositionRequest r){return service.create(r);}
 @GetMapping public List<PositionResponse> all(@RequestParam(required=false) PositionStatus status){return service.findAll(status);}
 @GetMapping("/{id}") public PositionResponse one(@PathVariable UUID id){return service.findById(id);}
 @PutMapping("/{id}") public PositionResponse update(@PathVariable UUID id,@Valid @RequestBody PositionRequest r){return service.update(id,r);}
 @PostMapping("/{id}/pause") public PositionResponse pause(@PathVariable UUID id){return service.changeStatus(id,PositionStatus.PAUSED);}
 @PostMapping("/{id}/resume") public PositionResponse resume(@PathVariable UUID id){return service.changeStatus(id,PositionStatus.ACTIVE);}
 @PostMapping("/{id}/close") public PositionResponse close(@PathVariable UUID id){return service.close(id);}
 @GetMapping("/{id}/calculations") public PositionCalculationResponse calculations(@PathVariable UUID id){return service.calculate(id);}
}