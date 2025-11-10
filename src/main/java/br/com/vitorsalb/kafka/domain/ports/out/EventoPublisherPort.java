package br.com.vitorsalb.kafka.domain.ports.out;

import br.com.vitorsalb.kafka.domain.entities.Evento;

public interface EventoPublisherPort {

    void publicar(Evento evento);
}
