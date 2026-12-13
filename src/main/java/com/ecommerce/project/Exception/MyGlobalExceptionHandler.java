package com.ecommerce.project.Exception;

import com.ecommerce.project.Payload.APIResponse;
import org.apache.catalina.connector.Response;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class MyGlobalExceptionHandler {
     @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HashMap<String,String>> myMethodArgumentNotvalidException(MethodArgumentNotValidException e)
     {
         HashMap<String,String> resonse=new HashMap<>();
         e.getBindingResult().getAllErrors()
                 .forEach(err->{
                     String fieldName=((FieldError)err).getField();
                     String message=err.getDefaultMessage();
                     resonse.put(fieldName,message);
                 });
         return new ResponseEntity<HashMap<String,String>>(resonse,HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse> myResourceNotFoundException(ResourceNotFoundException e)
    {
        String message=e.getMessage();
        APIResponse response=new APIResponse(message,false);
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler(APIException.class)
    public ResponseEntity<APIResponse> myAPIException(APIException e)
    {
        String message=e.getMessage();
        APIResponse exception=new APIResponse(message,false);
        return new ResponseEntity<>(exception,HttpStatus.BAD_REQUEST);

    }
}
