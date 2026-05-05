package br.com.arua.mensageria.worker;

import br.com.arua.mensageria.entity.Evento;
import br.com.arua.mensageria.service.EventoService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EventoWorker {

    private final EventoService service;

    public EventoWorker(EventoService service) {
        this.service = service;
    }

    @Scheduled(fixedDelay = 5000)
    public void workerPagamento() {
        // Agora o service busca especificamente por PAGAMENTO
        System.out.println(">>> Worker de Pagamento checando o banco...");
        var eventos = service.buscarParaProcessar("PAGAMENTO");

        for (Evento e : eventos) {
            System.out.println("Processando Pagamento ID: " + e.getId());
            // Aqui você chamaria para processar pagamento.
            service.atualizar(e.getId(), Evento.StatusEvento.CONCLUIDO, "Pagamento realizado");
        }
    }

    @Scheduled(fixedDelay = 5000)
    public void workerNotificacao() {
      //mesma ideia de cima
        var eventos = service.buscarParaProcessar("NOTIFICACAO");
        
        for (Evento e : eventos) {
            System.out.println("Enviando Notificação ID: " + e.getId());
            // ainda é a mesma ideia
            service.atualizar(e.getId(), Evento.StatusEvento.CONCLUIDO, "Notificação enviada");
        }
    }
}