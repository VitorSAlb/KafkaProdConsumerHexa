package br.com.vitorsalb.kafka.domain.ports.in;


public interface CriarEventoUseCase {

    void criar(String mensagem);
}
