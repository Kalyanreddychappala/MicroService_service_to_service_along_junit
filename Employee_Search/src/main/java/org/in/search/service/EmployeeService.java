package org.in.search.service;

import org.in.search.dto.EmployeeDto;
import org.in.search.exception.DataNotExisted;

public interface EmployeeService {
	
	public EmployeeDto getEmployee(int id) throws DataNotExisted;

}
