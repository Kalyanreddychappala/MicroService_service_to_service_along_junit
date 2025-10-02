package org.in.registration.globalException;

import java.util.HashMap;
import java.util.Map;

import org.in.registration.exception.DataAlreadyExisted;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(exception= {DataAlreadyExisted.class})
	public ResponseEntity<Object> handleException(Exception e){
		Map<String, String> error=new HashMap<>();
		error.put("Message", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
}
