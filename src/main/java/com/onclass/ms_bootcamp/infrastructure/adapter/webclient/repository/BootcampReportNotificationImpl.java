package com.onclass.ms_bootcamp.infrastructure.adapter.webclient.repository;

import com.onclass.ms_bootcamp.domain.model.Bootcamp;
import com.onclass.ms_bootcamp.domain.repository.BootcampReportNotification;
import com.onclass.ms_bootcamp.domain.repository.CapabilityRepository;
import com.onclass.ms_bootcamp.infrastructure.adapter.webclient.dto.BootcampReportRequestDto;
import com.onclass.ms_bootcamp.infrastructure.adapter.webclient.mapper.BootcampReportRequestMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class BootcampReportNotificationImpl implements BootcampReportNotification {

    private static final String ERROR_SENDING_REPORT = "Failed to notify bootcamp creation {}: {}";

    private final WebClient reportWebClient;
    private final CapabilityRepository capabilityRepository;
    private final BootcampReportRequestMapper bootcampReportRequestMapper;

    @Override
    public Mono<Void> notifyBootcampCreated(Bootcamp bootcamp) {
        return capabilityRepository.findCapabilitiesByBootcampId(bootcamp.getId())
            .collectList()
            .flatMap(capabilities -> {
                BootcampReportRequestDto bootcampReportRequestDto =
                    bootcampReportRequestMapper.toBootcampReportRequestDto(bootcamp, capabilities);

                return reportWebClient.post()
                    .uri("/api/v1/reports/bootcamps")
                    .bodyValue(bootcampReportRequestDto)
                    .retrieve()
                    .toBodilessEntity()
                    .then();
            })
            .doOnError(error -> log.error(ERROR_SENDING_REPORT, bootcamp.getId(), error.getMessage()))
            .onErrorResume(error -> Mono.empty());
    }
}
