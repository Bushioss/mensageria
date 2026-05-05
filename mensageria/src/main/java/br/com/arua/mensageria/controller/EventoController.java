package br.com.arua.mensageria.controller;

import br.com.arua.mensageria.entity.Evento;
import br.com.arua.mensageria.service.EventoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service) {
        this.service = service;
    }

    @PostMapping
    public Evento criar(@RequestBody Evento evento) {
        return service.criar(evento);
    }

    @GetMapping("/pendentes")
    public List<Evento> listar() {
        return service.listarPendentes();
    }

    @PatchMapping("/{id}")
    public Evento atualizar(
        @PathVariable Long id,
        @RequestBody Evento evento
    ) {
        return service.atualizar(id, evento.getStatus(), evento.getResultado());
    }
}