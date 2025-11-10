package br.com.vitorsalb.kafka.application.kafka;

import br.com.vitorsalb.kafka.domain.entities.Evento;
import br.com.vitorsalb.kafka.domain.ports.out.EventoPublisherPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaEventoProducerAdapter implements EventoPublisherPort {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topicName;

    public KafkaEventoProducerAdapter(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topic}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    @Override
    public void publicar(Evento evento) {
        try {
            kafkaTemplate.send(topicName, evento);
            System.out.printf("Message sent to topic '%s': %s\n", topicName, evento.getPayload());
        } catch (Exception e) {
            System.out.printf("Failed to send message to topic '%s': %s\n", topicName, evento.getPayload());
            System.out.println("Error sending message to Kafka: " + e.getMessage());
        }
    }
}
