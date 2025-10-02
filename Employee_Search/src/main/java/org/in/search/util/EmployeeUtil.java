package org.in.search.util;

import org.in.search.dto.EmployeeDto;
import org.in.search.entity.Employee;
import org.springframework.beans.BeanUtils;

public class EmployeeUtil {
	
	public static Employee convertToEntity(EmployeeDto dto) {
		Employee emp=new Employee(dto.getEno(),dto.getEname(),dto.getEsal(),dto.getEaddr());
		return emp;
	}
	
	public static EmployeeDto convertToDto(Employee emp) {
		EmployeeDto dto=new EmployeeDto();
		BeanUtils.copyProperties(emp, dto);
		return dto;
	}

}
