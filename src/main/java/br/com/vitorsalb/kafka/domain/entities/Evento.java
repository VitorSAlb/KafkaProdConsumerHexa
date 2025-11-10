package br.com.vitorsalb.kafka.domain.entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Evento {

    private String id;
    private String payload;
    private LocalDateTime createdAt;

    public Evento(String payload) {
        this.id = UUID.randomUUID().toString();
        this.payload = payload;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getPayload() {
        return payload;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
