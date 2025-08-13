package io.taskflow.app.web;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice public class GlobalExceptionHandler {
  @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,Object>> handleIllegalArgument(IllegalArgumentException ex){
    Map<String,Object> body=new HashMap<>(); body.put("error","BAD_REQUEST"); body.put("message",ex.getMessage()); return new ResponseEntity<>(body,HttpStatus.BAD_REQUEST);}
  @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,Object>> handleValidation(MethodArgumentNotValidException ex){
    Map<String,Object> body=new HashMap<>(); body.put("error","VALIDATION_ERROR");
    body.put("message",ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).toList()); return new ResponseEntity<>(body,HttpStatus.BAD_REQUEST);}
}