package com.ibrahim.stockguardian.web;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.*;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException e){return body(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler({InvalidPositionException.class,IllegalArgumentException.class}) ResponseEntity<Map<String,Object>> badRequest(RuntimeException e){return body(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException e){
  Map<String,String> details=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(x->details.putIfAbsent(x.getField(),x.getDefaultMessage()));
  Map<String,Object> b=new LinkedHashMap<>();b.put("timestamp",OffsetDateTime.now(ZoneOffset.UTC));b.put("status",400);b.put("error","Validation failed");b.put("details",details);return ResponseEntity.badRequest().body(b);
 }
 private ResponseEntity<Map<String,Object>> body(HttpStatus s,String m){Map<String,Object>b=new LinkedHashMap<>();b.put("timestamp",OffsetDateTime.now(ZoneOffset.UTC));b.put("status",s.value());b.put("error",s.getReasonPhrase());b.put("message",m);return ResponseEntity.status(s).body(b);}
}