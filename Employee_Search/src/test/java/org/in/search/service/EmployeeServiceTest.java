package org.in.search.service;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;

import org.in.search.dto.EmployeeDto;
import org.in.search.entity.Employee;
import org.in.search.exception.DataNotExisted;
import org.in.search.repo.EmployeeRepository;
import org.in.search.util.EmployeeUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
	@Mock
	private EmployeeRepository repo;
	@InjectMocks
	private EmployeeServiceImpl service;
	
	@Test
	public void testGetEmployee()throws DataNotExisted{
		EmployeeDto dto = new EmployeeDto(1,"pavan",4500.0f,"vooturu");
        Employee entity = EmployeeUtil.convertToEntity(dto);
        Optional<Employee> expected=Optional.ofNullable(entity);
        when(repo.findById(dto.getEno())).thenReturn(expected);
        EmployeeDto actual=service.getEmployee(dto.getEno());
        assertEquals(dto, actual);
		
	}
	@Test
	public void testGetEmployeeFail()throws DataNotExisted{
		EmployeeDto dto = new EmployeeDto(1,"pavan",4500.0f,"vooturu");
        Employee entity = EmployeeUtil.convertToEntity(dto);
        Optional<Employee> expected=Optional.ofNullable(null);
        when(repo.findById(dto.getEno())).thenReturn(expected);
        assertThrows(DataNotExisted.class, ()->service.getEmployee(dto.getEno()));
	}
}
