package com.reservehub.api.services;

import com.reservehub.api.dtos.CatalogServiceDtoRequest;
import com.reservehub.api.dtos.CatalogServiceDtoResponse;
import com.reservehub.api.exceptions.ResourceNotFoundException;
import com.reservehub.api.mappers.CatalogServiceMapper;
import com.reservehub.api.models.CatalogService;
import com.reservehub.api.models.State;
import com.reservehub.api.repositories.CatalogServiceRepository;
import com.reservehub.api.repositories.StateRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CatalogServiceItemServiceTest {

    @Mock
    private CatalogServiceRepository catalogServiceRepository;

    @Mock
    private StateRepository stateRepository;

    @Mock
    private CatalogServiceMapper mapper;

    @InjectMocks
    private CatalogServiceItemService service;

    @Test
    void getServiceById_whenExists_returnsDto(){

        Integer id = 1;

        CatalogService serviceInDb = new CatalogService();
        serviceInDb.setId(id);
        serviceInDb.setName("Corte de pelo");
        serviceInDb.setDescription("Corte básico");
        serviceInDb.setDurationMin(60);

        CatalogServiceDtoResponse dtoResponse = new CatalogServiceDtoResponse(
                id,
                "Corte de pelo",
                "Corte básico",
                60,
                "Active"
        );

        when(catalogServiceRepository.findById(id)).thenReturn(Optional.of(serviceInDb));
        when(mapper.toServiceResponse(serviceInDb)).thenReturn(dtoResponse);

        CatalogServiceDtoResponse result = service.getServiceById(id);

        assertEquals(dtoResponse, result);
    }

    @Test
    void getServiceById_whenNoExists_throwsResourceNotFoundException(){
        Integer id = 99;
        when(catalogServiceRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getServiceById(id));
    }

    @Test
    void getAllServices_whenHasService_returnsMappedList(){

        CatalogService service1 = new CatalogService();
        service1.setId(1);
        service1.setName("Corte de pelo");
        service1.setDescription("Corte básico");
        service1.setDurationMin(60);

        CatalogService service2 = new CatalogService();
        service2.setId(2);
        service2.setName("Tinte");
        service2.setDescription("Tinte completo");
        service2.setDurationMin(120);

        CatalogServiceDtoResponse dto1 = new CatalogServiceDtoResponse(
                1,
                "Corte de pelo",
                "Corte básico",
                60,
                "Active");

        CatalogServiceDtoResponse dto2 = new CatalogServiceDtoResponse(
                1,
                "Tinte",
                "Tinte completo",
                120,
                "Active");

        when(catalogServiceRepository.findAll()).thenReturn(List.of(service1, service2));
        when(mapper.toServiceResponse(service1)).thenReturn(dto1);
        when(mapper.toServiceResponse(service2)).thenReturn(dto2);

        List<CatalogServiceDtoResponse> result = service.getAllServices();

        assertEquals(2, result.size());
        assertEquals(dto1, result.get(0));
        assertEquals(dto2, result.get(1));
    }

    @Test
    void getAllServices_whenEmpty_returnsEmptyList(){
        when(catalogServiceRepository.findAll()).thenReturn(List.of());
        List<CatalogServiceDtoResponse> result = service.getAllServices();
        assertTrue(result.isEmpty());
    }

    @Test
    void getService_whenCreateService_returnServiceDto(){

        CatalogService service1 = new CatalogService();
        service1.setId(1);
        service1.setName("Corte de pelo");
        service1.setDescription("Corte básico");
        service1.setDurationMin(60);

        State state = new State();
        state.setStateName("Active");

        CatalogServiceDtoRequest request = new CatalogServiceDtoRequest();
        request.setName("Corte de pelo");
        request.setDescription("Corte básico");
        request.setDurationMin(60);
        request.setStateName("Active");

        CatalogServiceDtoResponse dto = new CatalogServiceDtoResponse(
                1,
                "Corte de pelo",
                "Corte básico",
                60,
                state.getStateName()
        );

        when(catalogServiceRepository.save(service1)).thenReturn(service1);
        when(mapper.toServiceResponse(service1)).thenReturn(dto);
        when(mapper.toService(request, state)).thenReturn(service1);
        when(stateRepository.findByStateName("Active")).thenReturn(Optional.of(state));

        CatalogServiceDtoResponse result = service.createService(request);

        assertEquals(dto, result);
    }

    @Test
    void getService_whenStateNotFound_throwsResourceNotFoundException(){
        CatalogServiceDtoRequest request = new CatalogServiceDtoRequest();
        request.setName("Corte de pelo");
        request.setDescription("Corte básico");
        request.setDurationMin(60);
        request.setStateName("Active");

        when(stateRepository.findByStateName("Active")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.createService(request));
    }

    @Test
    void updateServiceById_whenServiceAndStateExist_returnUpdatedDto(){

        Integer id = 1;
        CatalogService service1 = new CatalogService();
        service1.setId(id);
        service1.setName("Corte de pelo");
        service1.setDescription("Corte básico");
        service1.setDurationMin(60);

        CatalogServiceDtoRequest request = new CatalogServiceDtoRequest();
        request.setName("Tinte");
        request.setDescription("Tinte completo");
        request.setDurationMin(120);
        request.setStateName("Active");


    }
}
