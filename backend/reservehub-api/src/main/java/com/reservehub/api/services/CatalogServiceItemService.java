package com.reservehub.api.services;

import com.reservehub.api.dtos.CatalogServiceDtoRequest;
import com.reservehub.api.dtos.CatalogServiceDtoResponse;
import com.reservehub.api.exceptions.ResourceNotFoundException;
import com.reservehub.api.mappers.CatalogServiceMapper;
import com.reservehub.api.models.CatalogService;
import com.reservehub.api.models.State;
import com.reservehub.api.repositories.CatalogServiceRepository;
import com.reservehub.api.repositories.StateRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CatalogServiceItemService {

    private final CatalogServiceRepository catalogServiceRepository;
    private final StateRepository stateRepository;
    private final CatalogServiceMapper mapper;

    public CatalogServiceItemService(CatalogServiceRepository catalogServiceRepository, StateRepository stateRepository,
                                     CatalogServiceMapper mapper){
        this.catalogServiceRepository = catalogServiceRepository;
        this.stateRepository = stateRepository;
        this.mapper = mapper;
    }

    // Obtiene una lista de todos Servicios
    public List<CatalogServiceDtoResponse> getAllServices(){
        List<CatalogServiceDtoResponse> response = new ArrayList<>();

        List<CatalogService> catalogServiceList = catalogServiceRepository.findAll();

        catalogServiceList.forEach(catalogService -> {
            response.add(mapper.toServiceResponse(catalogService));
        });

        return response;
    }

    // Crea un nuevo servicio
    public CatalogServiceDtoResponse createService(CatalogServiceDtoRequest request){

        State state = stateRepository.findByStateName("Active")
                .orElseThrow(() -> new ResourceNotFoundException("State not found"));

        CatalogService newCatalogService = mapper.toService(request, state);

        CatalogService response = catalogServiceRepository.save(newCatalogService);

        return mapper.toServiceResponse(response);
    }

    // Busca un Servicio por Id
    public CatalogServiceDtoResponse getServiceById(Integer id){

        CatalogService service = catalogServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service " + id + " not found"));

        CatalogServiceDtoResponse response = mapper.toServiceResponse(service);

        return response;
    }

    // Actualiza un servicio existente
    public CatalogServiceDtoResponse updateServiceById(Integer id, CatalogServiceDtoRequest request){
        CatalogService service = catalogServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service " + id + " not found"));

        service.setName(request.getName());
        service.setDescription(request.getDescription());
        service.setDurationMin(request.getDurationMin());

        State newState = stateRepository.findByStateName(request.getStateName())
                .orElseThrow(() -> new ResourceNotFoundException("State " + request.getStateName() + " not found"));

        service.setState(newState);

        CatalogService serviceUpdated = catalogServiceRepository.save(service);

        CatalogServiceDtoResponse response = mapper.toServiceResponse(serviceUpdated);

        return response;
    }

    // Marca un servicio como Desactivado
    public void deleteService(Integer id){
        CatalogService service = catalogServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service " + id + " not found"));

        State inactiveState = stateRepository.findByStateName("Inactive")
                        .orElseThrow(() -> new ResourceNotFoundException("State not found"));

        service.setState(inactiveState);

        catalogServiceRepository.save(service);
    }
}
