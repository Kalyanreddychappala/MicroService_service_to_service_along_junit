package org.in.search.service;

import org.in.search.dto.EmployeeDto;
import org.in.search.exception.DataNotExisted;
import org.in.search.repo.EmployeeRepository;
import org.in.search.util.EmployeeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository repo;
	@Override
	public EmployeeDto getEmployee(int id) throws DataNotExisted {
		if(repo.findById(id).isEmpty()) {
			throw new DataNotExisted("No Employee Existed: "+id);
		}
		return EmployeeUtil.convertToDto(repo.findById(id).get());
	}

}
