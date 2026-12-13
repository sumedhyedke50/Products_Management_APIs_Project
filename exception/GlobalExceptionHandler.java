package springpractic.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;
import springpractic.dto.ExceptionDto;
import springpractic.dto.MethodArgumentsValidationExceptionDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ExceptionDto> handleRuntimeException(RuntimeException e , HttpServletRequest http) {
		
		ExceptionDto ex = new ExceptionDto(LocalDateTime.now(),
				HttpStatus.INTERNAL_SERVER_ERROR.value() , 
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
				e.getMessage(),
				http.getRequestURI());
		
		return ResponseEntity.
				status(HttpStatus.INTERNAL_SERVER_ERROR).
				body(ex);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ExceptionDto> handleGeneralException(Exception e , HttpServletRequest http) {
		ExceptionDto ex = new ExceptionDto(LocalDateTime.now(),
				HttpStatus.INTERNAL_SERVER_ERROR.value() , 
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
				e.getMessage(),
				http.getRequestURI());
		
		return ResponseEntity.
				status(HttpStatus.INTERNAL_SERVER_ERROR).
				body(ex);
	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ExceptionDto> 
		resourceNotFoundException(ResourceNotFoundException e , HttpServletRequest http)
	{ExceptionDto ex = new ExceptionDto(LocalDateTime.now(),
			HttpStatus.NOT_FOUND.value() , 
			HttpStatus.NOT_FOUND.getReasonPhrase(),
			e.getMessage(),
			http.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex);
	}
	
	@ExceptionHandler(DublicateResourceException.class)
	public ResponseEntity<ExceptionDto> 
		dublicateResourceException(DublicateResourceException e , HttpServletRequest http)
	{
		
		ExceptionDto ex = new ExceptionDto(LocalDateTime.now(),
				HttpStatus.CONFLICT.value() , 
				HttpStatus.CONFLICT.getReasonPhrase(),
				e.getMessage(),
				http.getRequestURI());
		
		return ResponseEntity.
				status(HttpStatus.CONFLICT).
				body(ex);			
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<MethodArgumentsValidationExceptionDto> 
	handleMethodArgumentsNotValidException(MethodArgumentNotValidException ex ,
			HttpServletRequest http){
		
		Map<String, String> fieldErrors= new HashMap<String, String>();
		
      ex.getBindingResult().
      		getFieldErrors().
      			forEach(e-> fieldErrors.put(e.getField(), e.getDefaultMessage()));
      MethodArgumentsValidationExceptionDto exceptionResponse = new MethodArgumentsValidationExceptionDto(
    		  LocalDateTime.now(), 
    		  HttpStatus.BAD_REQUEST.value(),
    		  HttpStatus.BAD_REQUEST.getReasonPhrase(),
    		  ex.getMessage() , 
    		  http.getRequestURI(),
    		  fieldErrors
    		  );
      
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionResponse);
	}
}
