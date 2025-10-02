package org.in.search.controller;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

import org.in.search.dto.EmployeeDto;
import org.in.search.exception.DataNotExisted;
import org.in.search.service.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@WebMvcTest(value = EmployeeController.class)
public class EmployeeControllerTest {
	@Autowired
	private EmployeeController controller;
	@MockBean
	private EmployeeServiceImpl service;
	@Test
	public void testGetEmployee()throws DataNotExisted{
		EmployeeDto dto=new EmployeeDto(1,"pavan",4500.0f,"vooturu");
		when(service.getEmployee(dto.getEno())).thenReturn(dto);
		ResponseEntity<Object> actual=controller.getEmployee(dto.getEno());
		assertEquals(actual.getStatusCode(), HttpStatus.OK);
	}
	@Test
	public void testGetEmployeeFail()throws DataNotExisted{
		EmployeeDto dto=new EmployeeDto(1,"pavan",4500.0f,"vooturu");
		when(service.getEmployee(dto.getEno())).thenThrow(DataNotExisted.class);
		assertThrows(DataNotExisted.class, ()->controller.getEmployee(dto.getEno()));
	}
}
