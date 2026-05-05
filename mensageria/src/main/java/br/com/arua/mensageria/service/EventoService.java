package br.com.arua.mensageria.service;

import br.com.arua.mensageria.entity.Evento;
import br.com.arua.mensageria.repository.EventoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class EventoService {

    private final EventoRepository repository;

    public EventoService(EventoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Evento criar(Evento evento) {
        return repository.save(evento);
    }

    @Transactional(readOnly = true)
    public List<Evento> listarPendentes() {
        return repository.findByStatusOrderByCriadoEmAsc(Evento.StatusEvento.PENDENTE);
    }

    @Transactional
    public Evento atualizar(Long id, Evento.StatusEvento status, String resultado) {
        Evento evento = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado com ID: " + id));

        evento.setStatus(status);
        evento.setResultado(resultado);
        evento.setProcessadoEm(Instant.now());

        return repository.save(evento);
    }


    @Transactional
    public List<Evento> buscarParaProcessar(String tipo) {
        List<Evento> eventos = repository.findTop5ByStatusAndTipoOrderByCriadoEmAsc(
                Evento.StatusEvento.PENDENTE, tipo);

        for (Evento e : eventos) {
            e.setStatus(Evento.StatusEvento.PROCESSANDO);
        }

        return repository.saveAll(eventos);
    }
} 