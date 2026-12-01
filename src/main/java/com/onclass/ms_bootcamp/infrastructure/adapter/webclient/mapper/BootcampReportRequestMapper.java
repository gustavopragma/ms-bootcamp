package com.onclass.ms_bootcamp.infrastructure.adapter.webclient.mapper;

import com.onclass.ms_bootcamp.domain.model.Bootcamp;
import com.onclass.ms_bootcamp.domain.model.Capability;
import com.onclass.ms_bootcamp.infrastructure.adapter.webclient.dto.BootcampReportRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BootcampReportRequestMapper {

    private final CapabilityClientDtoMapper capabilityClientDtoMapper;

    public BootcampReportRequestDto toBootcampReportRequestDto(
        Bootcamp bootcamp,
        List<Capability> capabilities
    ) {
        return new BootcampReportRequestDto(
            bootcamp.getId(),
            bootcamp.getName(),
            bootcamp.getDescription(),
            bootcamp.getLaunchDate(),
            bootcamp.getDuration(),
            capabilities.stream()
                .map(capabilityClientDtoMapper::toDto).toList()
        );
    }
}
