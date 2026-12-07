package com.reservehub.api.mappers;

import com.reservehub.api.dtos.CatalogServiceDtoRequest;
import com.reservehub.api.dtos.CatalogServiceDtoResponse;
import com.reservehub.api.models.CatalogService;
import com.reservehub.api.models.State;
import org.springframework.stereotype.Component;

@Component
public class CatalogServiceMapper {

    public CatalogService toService(CatalogServiceDtoRequest serviceDtoRequest, State state){
        CatalogService service = new CatalogService();

        service.setName(serviceDtoRequest.getName());
        service.setDescription(serviceDtoRequest.getDescription());
        service.setDurationMin(serviceDtoRequest.getDurationMin());
        service.setState(state);

        return service;
    }

    public CatalogServiceDtoResponse toServiceResponse(CatalogService service){
        CatalogServiceDtoResponse response = new CatalogServiceDtoResponse(
                service.getId(),
                service.getName(),
                service.getDescription(),
                service.getDurationMin(),
                service.getState().getStateName()
        );

        return response;
    }

}
