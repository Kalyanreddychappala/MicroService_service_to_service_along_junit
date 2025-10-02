package org.in.registration.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.in.registration.dto.EmployeeDto;
import org.in.registration.entity.Employee;
import org.in.registration.exception.DataAlreadyExisted;
import org.in.registration.repository.EmployeeRepository;
import org.in.registration.util.EmployeeUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @InjectMocks
    private EmployeeServiceImpl service;

    @Mock
    private EmployeeRepository repo;

    @Mock
    private WebClient webClient;

    @SuppressWarnings({"rawtypes","unchecked"})
    private void mockWebClient(EmployeeDto dto, Mono<EmployeeDto> monoResponse) {
        WebClient.RequestHeadersUriSpec urispec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headerspec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);

        lenient().when(webClient.get()).thenReturn(urispec);
        lenient().when(urispec.uri("/get/{id}", dto.getEno())).thenReturn(headerspec);
        lenient().when(headerspec.retrieve()).thenReturn(responseSpec);
        lenient().when(responseSpec.bodyToMono(EmployeeDto.class)).thenReturn(monoResponse); // ✅ FIXED
    }

    @Test
    public void testAddSuccess() throws DataAlreadyExisted {
        EmployeeDto dto = new EmployeeDto(1,"pavan",4500.0f,"vooturu");
        Employee entity = EmployeeUtil.convertToEntity(dto);

        // Simulate no existing employee
        mockWebClient(dto, Mono.empty());
        when(repo.save(entity)).thenReturn(entity);

        EmployeeDto actual = service.add(dto);

        assertEquals(dto, actual);
    }

    @Test
    public void testAddFail() {
        EmployeeDto dto = new EmployeeDto(1,"pavan",4500.0f,"vooturu");

        // Simulate existing employee
        mockWebClient(dto, Mono.just(dto));

        DataAlreadyExisted exception = assertThrows(DataAlreadyExisted.class, () -> {
            service.add(dto);
        });

        assertEquals("Employee Details already Existed: " + dto.getEno(), exception.getMessage());
    }
}
