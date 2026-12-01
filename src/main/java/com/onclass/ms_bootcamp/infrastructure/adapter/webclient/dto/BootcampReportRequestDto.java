package com.onclass.ms_bootcamp.infrastructure.adapter.webclient.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BootcampReportRequestDto {
    private Long bootcampId;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private List<CapabilityClientDto> capabilities;
}
