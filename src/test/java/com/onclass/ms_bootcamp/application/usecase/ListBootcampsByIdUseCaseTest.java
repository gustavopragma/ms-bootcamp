package com.onclass.ms_bootcamp.application.usecase;

import com.onclass.ms_bootcamp.domain.model.Bootcamp;
import com.onclass.ms_bootcamp.domain.repository.BootcampRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListBootcampsByIdUseCaseTest {

    @Mock
    private BootcampRepository bootcampRepository;

    @InjectMocks
    private ListBootcampsByIdUseCase listBootcampsByIdUseCase;

    @Test
    void getBootcampsByIdSuccess() {
        List<Long> ids = List.of(1L, 2L);
        Bootcamp bootcamp1 = new Bootcamp(
            1L,
            "Java WebFlux",
            "Descripción 1",
            LocalDate.of(2026, 3, 1),
            8,
            List.of(),
            null
        );

        Bootcamp bootcamp2 = new Bootcamp(
            2L,
            "Cloud AWS",
            "Descripción 2",
            LocalDate.of(2026, 5, 1),
            6,
            List.of(),
            null
        );

        when(bootcampRepository.findAllByIds(ids)).thenReturn(Flux.just(bootcamp1, bootcamp2));

        StepVerifier.create(listBootcampsByIdUseCase.getBootcampsById(ids))
            .expectNext(bootcamp1, bootcamp2)
            .verifyComplete();

        verify(bootcampRepository).findAllByIds(ids);
    }

    @Test
    void getEmptyWhenBootcampIdsNotFound() {
        List<Long> ids = List.of(99L);

        when(bootcampRepository.findAllByIds(ids)).thenReturn(Flux.empty());

        StepVerifier.create(listBootcampsByIdUseCase.getBootcampsById(ids))
            .verifyComplete();

        verify(bootcampRepository).findAllByIds(ids);
    }
}