package com.onclass.ms_bootcamp.application.usecase;

import com.onclass.ms_bootcamp.domain.model.Bootcamp;
import com.onclass.ms_bootcamp.domain.repository.BootcampRepository;
import reactor.core.publisher.Flux;

import java.util.List;

public class ListBootcampsByIdUseCase {

    private final BootcampRepository bootcampRepository;

    public ListBootcampsByIdUseCase(BootcampRepository bootcampRepository) {
        this.bootcampRepository = bootcampRepository;
    }

    public Flux<Bootcamp> getBootcampsById(List<Long> bootcampIds) {
        return bootcampRepository.findAllByIds(bootcampIds);
    }
}
