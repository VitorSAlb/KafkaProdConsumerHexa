package br.com.vitorsalb.kafka.application.controllers;

import br.com.vitorsalb.kafka.domain.ports.in.CriarEventoUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/event")
public class EventoController {

    private final CriarEventoUseCase criarEventoUseCase;

    public EventoController(CriarEventoUseCase criarEventoUseCase) {
        this.criarEventoUseCase = criarEventoUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody String mensagem) {
        criarEventoUseCase.criar(mensagem);
        return ResponseEntity.ok().build();
    }
}
