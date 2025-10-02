package org.in.registration.service;

import org.in.registration.dto.EmployeeDto;
import org.in.registration.exception.DataAlreadyExisted;

public interface EmployeeService {
	
	public EmployeeDto add(EmployeeDto dto) throws DataAlreadyExisted;

}
