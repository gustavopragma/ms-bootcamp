package com.onclass.ms_bootcamp.infrastructure.adapter.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class GetBootcampsByIdRequestDto {
    @Schema(description = "List of bootcamp ids to associate", example = "[1, 2]")
    @NotEmpty(message = "bootcamp ids list cannot be empty")
    private List<Long> bootcampIds;
}
