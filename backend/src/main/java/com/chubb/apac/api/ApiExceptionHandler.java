package com.chubb.apac.api;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(EntityNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String,String> notFound(RuntimeException e){return Map.of("error",e.getMessage());}
 @ExceptionHandler({IllegalStateException.class,IllegalArgumentException.class}) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,String> badRequest(RuntimeException e){return Map.of("error",e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,String> validation(MethodArgumentNotValidException e){
  String message=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Invalid request");
  return Map.of("error",message);
 }
}
