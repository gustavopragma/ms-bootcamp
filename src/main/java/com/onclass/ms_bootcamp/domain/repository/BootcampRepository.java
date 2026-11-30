package com.onclass.ms_bootcamp.domain.repository;

import com.onclass.ms_bootcamp.domain.model.Bootcamp;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface BootcampRepository {
    Mono<Boolean> existsByName(String name);
    Mono<Bootcamp> save(Bootcamp bootcamp);
    Mono<Void> deleteById(Long id);
    Flux<Bootcamp> findAll();
    Mono<Bootcamp> findById(Long id);
    Flux<Bootcamp> findAllByIds(List<Long> bootcampIds);
    Mono<Void> saveWithId(Bootcamp bootcamp);
}