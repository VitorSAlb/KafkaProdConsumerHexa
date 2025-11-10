package br.com.vitorsalb.kafka.application.service;

import br.com.vitorsalb.kafka.domain.entities.Evento;
import br.com.vitorsalb.kafka.domain.ports.in.CriarEventoUseCase;
import br.com.vitorsalb.kafka.domain.ports.out.EventoPublisherPort;
import org.springframework.stereotype.Service;

@Service
public class CriarEventoService implements CriarEventoUseCase {

    private final EventoPublisherPort publisherPort;

    public CriarEventoService(EventoPublisherPort publisherPort) {
        this.publisherPort = publisherPort;
    }

    @Override
    public void criar(String mensagem) {
        Evento evento = new Evento(mensagem);
        publisherPort.publicar(evento);
    }
}
