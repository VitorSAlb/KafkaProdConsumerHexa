package br.com.vitorsalb.kafka.application.kafka;

import br.com.vitorsalb.kafka.domain.entities.dto.EventoDto;
import br.com.vitorsalb.kafka.domain.ports.in.CriarEventoUseCase;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.DltStrategy;
import org.springframework.stereotype.Component;

@Component
public class KafkaEventoConsumerAdapter {

    private final CriarEventoUseCase criarEventoUseCase;

    public KafkaEventoConsumerAdapter(CriarEventoUseCase criarEventoUseCase) {
        this.criarEventoUseCase = criarEventoUseCase;
    }

    @RetryableTopic(
            attempts = "1",
            dltStrategy = DltStrategy.ALWAYS_RETRY_ON_ERROR)
    @KafkaListener(topics = "message-topic", groupId = "message-group")
    public void consumir(EventoDto eventoDto) {
        System.out.println("Received message from topic " + "message-topic " + eventoDto.payload());

        try {
            criarEventoUseCase.criar(eventoDto.payload());
            System.out.println("Message processed successfully: " + eventoDto.payload());
        } catch (Exception e) {
            System.out.println("Error processing message: " + e.getMessage());
            throw e; // Rethrow the exception to trigger retry mechanism
        }
    }
}
