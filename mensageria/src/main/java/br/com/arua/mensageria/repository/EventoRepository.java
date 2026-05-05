package br.com.arua.mensageria.repository;

import br.com.arua.mensageria.entity.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    // Busca todos os eventos por status 
    List<Evento> findByStatusOrderByCriadoEmAsc(Evento.StatusEvento status);

    
    List<Evento> findTop5ByStatusAndTipoOrderByCriadoEmAsc(Evento.StatusEvento status, String tipo);
}