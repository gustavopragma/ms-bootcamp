package com.onclass.ms_bootcamp.domain.repository;

import com.onclass.ms_bootcamp.domain.model.Bootcamp;
import reactor.core.publisher.Mono;

public interface BootcampReportNotification {
    Mono<Void> notifyBootcampCreated(Bootcamp bootcamp);
}
