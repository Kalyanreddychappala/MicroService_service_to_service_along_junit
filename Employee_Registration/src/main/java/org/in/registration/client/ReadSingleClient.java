
package org.in.registration.client;
  
  import org.in.registration.dto.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import
  org.springframework.web.bind.annotation.GetMapping;
import
  org.springframework.web.bind.annotation.PathVariable;
  
  @FeignClient(name="Employee_Search",url="http://host.docker.internal:9091")
  public interface ReadSingleClient {
  
  @GetMapping("/get/{eno}")
  EmployeeDto getData(@PathVariable int eno);
  
  }
 