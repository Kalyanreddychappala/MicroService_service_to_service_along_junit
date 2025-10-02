package org.in.search.controller;

import org.in.search.dto.EmployeeDto;
import org.in.search.exception.DataNotExisted;
import org.in.search.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	@GetMapping("/get/{id}")
	public ResponseEntity<Object> getEmployee(@PathVariable int id) throws DataNotExisted{
		EmployeeDto response=service.getEmployee(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}

