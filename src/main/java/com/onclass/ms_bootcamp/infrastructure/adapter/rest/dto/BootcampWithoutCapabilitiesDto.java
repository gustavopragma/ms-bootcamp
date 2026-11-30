package com.onclass.ms_bootcamp.infrastructure.adapter.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BootcampWithoutCapabilitiesDto {
    private Long id;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
}
