package com.onclass.ms_bootcamp.infrastructure.router;

import com.onclass.ms_bootcamp.application.usecase.DeleteBootcampUseCase;
import com.onclass.ms_bootcamp.application.usecase.ListBootcampUseCase;
import com.onclass.ms_bootcamp.application.usecase.ListBootcampsByIdUseCase;
import com.onclass.ms_bootcamp.application.usecase.RegisterBootcampUseCase;
import com.onclass.ms_bootcamp.domain.exception.BusinessException;
import com.onclass.ms_bootcamp.domain.exception.ErrorCode;
import com.onclass.ms_bootcamp.domain.model.Bootcamp;
import com.onclass.ms_bootcamp.infrastructure.adapter.rest.dto.GetBootcampsByIdRequestDto;
import com.onclass.ms_bootcamp.infrastructure.adapter.rest.dto.RegisterBootcampRequestDto;
import com.onclass.ms_bootcamp.infrastructure.adapter.rest.mapper.BootcampRestMapper;
import com.onclass.ms_bootcamp.infrastructure.exceptionHandler.GlobalErrorWebExceptionHandler;
import com.onclass.ms_bootcamp.infrastructure.handler.BootcampHandler;
import com.onclass.ms_bootcamp.infrastructure.validation.ValidationDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebFluxTest
@Import({
    BootcampRouter.class,
    BootcampHandler.class,
    BootcampRestMapper.class,
    ValidationDto.class,
    GlobalErrorWebExceptionHandler.class,
    WebProperties.Resources.class
})
public class BootcampRouterTest {

    private static final String REGISTER_BOOTCAMP_PATH = "/api/v1/bootcamps";
    private static final String GET_BOOTCAMPS_PATH = "/api/v1/bootcamps";
    private static final String GET_BOOTCAMPS_BY_IDS = "/api/v1/bootcamps/by-ids";
    private static final String DELETE_BOOTCAMP = "/api/v1/bootcamps/{bootcampId}";

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private ListBootcampUseCase listBootcampUseCase;

    @MockitoBean
    private ListBootcampsByIdUseCase listBootcampsByIdUseCase;

    @MockitoBean
    private RegisterBootcampUseCase registerBootcampUseCase;

    @MockitoBean
    private DeleteBootcampUseCase deleteBootcampUseCase;

    @Test
    void registerBootcampSuccess() {
        RegisterBootcampRequestDto request = new RegisterBootcampRequestDto(
            "Bootcamp Reactivo",
            "WebFlux y Microservicios",
            LocalDate.of(2026, 12, 20),
            30,
            List.of(1L, 2L)
        );

        Bootcamp savedBootcamp = new Bootcamp(
            1L,
            "Bootcamp Reactivo",
            "WebFlux y Microservicios",
            LocalDate.of(2026, 12, 20),
            30,
            List.of(1L, 2L),
            null
        );

        when(registerBootcampUseCase.register(any(Bootcamp.class)))
            .thenReturn(Mono.just(savedBootcamp));

        webTestClient.post()
            .uri(REGISTER_BOOTCAMP_PATH)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange()
            .expectStatus().isCreated()
            .expectHeader().contentType(MediaType.APPLICATION_JSON)
            .expectBody()
            .jsonPath("$.id").isEqualTo(1)
            .jsonPath("$.name").isEqualTo("Bootcamp Reactivo");
    }

    @Test
    void errorWhenBusinessExceptionOccurs() {
        RegisterBootcampRequestDto request = new RegisterBootcampRequestDto(
            "Bootcamp Reactivo",
            "WebFlux y Microservicios",
            LocalDate.of(2026, 12, 20),
            30,
            List.of(1L, 2L)
        );

        ErrorCode expectedError = ErrorCode.BOOTCAMP_ALREADY_EXISTS;

        when(registerBootcampUseCase.register(any(Bootcamp.class)))
            .thenReturn(Mono.error(new BusinessException(expectedError)));

        webTestClient.post()
            .uri(REGISTER_BOOTCAMP_PATH)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange()
            .expectStatus().isEqualTo(expectedError.getStatusCode())
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(expectedError.getStatusCode())
            .jsonPath("$.code").isEqualTo(expectedError.getCode());
    }

    @Test
    void listBootcampsSuccess() {
        List<Bootcamp> bootcamps = List.of(
            new Bootcamp(
                1L,
                "Bootcamp Reactivo",
                "WebFlux y Microservicios",
                LocalDate.of(2026, 12, 20),
                30,
                null,
                List.of()
            )
        );

        when(listBootcampUseCase.getBootcamps(0, 10, "name", "ASC"))
            .thenReturn(Flux.fromIterable(bootcamps));

        webTestClient.get()
            .uri(uriBuilder -> uriBuilder
                .path(GET_BOOTCAMPS_PATH)
                .queryParam("page", 0)
                .queryParam("size", 10)
                .queryParam("sortBy", "name")
                .queryParam("sortDirection", "ASC")
                .build())
            .exchange()
            .expectStatus().isOk()
            .expectBody()
            .jsonPath("$.length()").isEqualTo(1)
            .jsonPath("$[0].name").isEqualTo("Bootcamp Reactivo");
    }

    @Test
    void errorWhenPaginationIsInvalid() {
        ErrorCode expectedError = ErrorCode.INVALID_PAGINATION_PARAMS;

        webTestClient.get()
            .uri("/api/v1/bootcamps?page=invalid&size=10")
            .exchange()
            .expectStatus().isEqualTo(expectedError.getStatusCode())
            .expectBody()
            .jsonPath("$.code").isEqualTo(expectedError.getCode());
    }

    @Test
    void getBootcampsByIdSuccess() {
        GetBootcampsByIdRequestDto request = new GetBootcampsByIdRequestDto(List.of(1L, 2L));
        List<Bootcamp> bootcamps = List.of(
            new Bootcamp(1L, "Bootcamp 1", "Desc 1", LocalDate.of(2026, 12, 20), 30, List.of(1L), null),
            new Bootcamp(2L, "Bootcamp 2", "Desc 2", LocalDate.of(2027, 2, 1), 45, List.of(2L), null)
        );

        when(listBootcampsByIdUseCase.getBootcampsById(List.of(1L, 2L)))
            .thenReturn(Flux.fromIterable(bootcamps));

        webTestClient.post()
            .uri(GET_BOOTCAMPS_BY_IDS)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange()
            .expectStatus().isOk()
            .expectBody()
            .jsonPath("$.length()").isEqualTo(2)
            .jsonPath("$[0].id").isEqualTo(1)
            .jsonPath("$[1].id").isEqualTo(2);
    }

    @Test
    void deleteBootcampSuccess() {
        when(deleteBootcampUseCase.deleteBootcamp(1L))
            .thenReturn(Mono.empty());

        webTestClient.delete()
            .uri(DELETE_BOOTCAMP, 1L)
            .exchange()
            .expectStatus().isNoContent();
    }
}
