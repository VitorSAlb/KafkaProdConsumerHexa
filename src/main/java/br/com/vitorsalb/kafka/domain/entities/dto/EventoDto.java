package br.com.vitorsalb.kafka.domain.entities.dto;

public record EventoDto(
        String id,
        String payload,
        String createdAt
) {
}
