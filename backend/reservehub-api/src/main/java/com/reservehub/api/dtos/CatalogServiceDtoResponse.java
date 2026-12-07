package com.reservehub.api.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CatalogServiceDtoResponse {

    private Integer id;
    private String name;
    private String description;
    private Integer durationMin;
    private String stateName;
}
