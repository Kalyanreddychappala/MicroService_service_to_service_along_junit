package org.in.registration.service;

import org.in.registration.client.ReadSingleClient;
import org.in.registration.dto.EmployeeDto;
import org.in.registration.exception.DataAlreadyExisted;
import org.in.registration.repository.EmployeeRepository;
import org.in.registration.util.EmployeeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	private EmployeeRepository repo;
	@Autowired
	private RestTemplate restTemplate;
	/*
	 * @Autowired private ReadSingleClient readsingleClient;
	 */
	 private final WebClient webClient;
	 
	 public EmployeeServiceImpl(EmployeeRepository repo, WebClient webClient) {
	        this.repo = repo;
	        this.webClient = webClient;
	    }

	

	
	@Override
	public EmployeeDto add(EmployeeDto dto) throws DataAlreadyExisted {
		
		//WebClient webClient=WebClient.create("http://host.docker.internal:9091");
		
		EmployeeDto search=null;
	
		try {
			//search=restTemplate.getForObject("http://host.docker.internal:9091/get/"+dto.getEno(), EmployeeDto.class);
			
			//search=readsingleClient.getData(dto.getEno());
			
			//search=webClient.get().uri("http://host.docker.internal:9091/get/{id}",dto.getEno())
					//.retrieve().bodyToMono(EmployeeDto.class).block();
			
			//search=webClient.get().uri("/get/{id}",dto.getEno())
					//.retrieve().bodyToMono(EmployeeDto.class).block();
			
			search=webClient.get().uri("/get/{id}",dto.getEno())
					.retrieve().bodyToMono(EmployeeDto.class).block();
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		if(search!=null) {
			throw new DataAlreadyExisted("Employee Details already Existed: "+dto.getEno());
		}
		return EmployeeUtil.convertToDto(repo.save(EmployeeUtil.convertToEntity(dto)));
	}

}
