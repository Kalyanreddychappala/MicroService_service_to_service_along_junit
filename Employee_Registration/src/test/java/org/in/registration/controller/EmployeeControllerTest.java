package org.in.registration.controller;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

import org.in.registration.dto.EmployeeDto;
import org.in.registration.exception.DataAlreadyExisted;
import org.in.registration.service.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@WebMvcTest(value=EmployeeController.class)
public class EmployeeControllerTest {
	@Autowired
	private EmployeeController controller;
	@SuppressWarnings("removal")
	@MockBean
	private EmployeeServiceImpl service;
	@Test
	public void testCreate()throws DataAlreadyExisted{
		EmployeeDto dto=new EmployeeDto(1,"pavan",4500.0f,"vooturu");
		when(service.add(dto)).thenReturn(dto);
		ResponseEntity<Object> actual=controller.create(dto);
		assertEquals(actual.getStatusCode(), HttpStatus.CREATED);
	}
	@Test
	public void testCreateFail()throws DataAlreadyExisted{
		EmployeeDto dto=new EmployeeDto(1,"pavan",4500.0f,"vooturu");
		when(service.add(dto)).thenThrow(DataAlreadyExisted.class);
		assertThrows(DataAlreadyExisted.class,()->controller.create(dto));
	}
}
