package com.meuprojeto.codechella.controller;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meuprojeto.codechella.entities.EventoDTO;
import com.meuprojeto.codechella.service.EventoService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@RestController			
@RequestMapping("/eventos")
public class EventoController {
	
	
	private final EventoService eventoService;
	private final Sinks.Many<EventoDTO> sinkEvento;
	
	public EventoController(EventoService eventoService) {
		this.eventoService = eventoService;
		this.sinkEvento = Sinks.many().multicast().onBackpressureBuffer(); // ele vai ser um Sink que recebe muitos dados, envia dados a todos os subscribers e segura dados caso o subscriber não tiver aguentando todos enviados.
	}
	
	@GetMapping
	public Flux<EventoDTO> obterTodos(){ // flux é o tipo que recebe 0 ou N  dados de forma reativa e não bloqueante
		return eventoService.obterTodos(); 
	}
	
	@GetMapping(value = "/{id}")
	public Mono<EventoDTO> obterPorId(@PathVariable Long id){ // flux é o tipo que recebe 0 ou N  dados de forma reativa e não bloqueante
		return eventoService.obterPorId(id); 
	}
	
	@GetMapping(value = "/tipo/{tipo}", produces = MediaType.TEXT_EVENT_STREAM_VALUE) // isso é SSE(mantém a conexão HTTP aberta para receber os dados ao vivo. Invés de esperar todos os dados, juntar e mandar de uma vez como json, ele vai enviando assim que ficar pronto em forma de texto
	public Flux<EventoDTO> obterPorTipo(@PathVariable String tipo){ 
		return Flux.merge(eventoService.obterPorTipo(tipo), sinkEvento.asFlux()) // está dizendo que vai juntar os dados que vão ser recebidos do "obterTipo" com os dados que forem enviados dps(quando ele receber o aviso que foi cadastrado um novo)
				.delayElements(Duration.ofSeconds(2));  // delay de 2 segundos entre cada dado
	}
	
	@PostMapping()
	public Mono<EventoDTO> adicionarEvento(@RequestBody EventoDTO eventoDTO){
		return eventoService.adicionarEvento(eventoDTO)
				.doOnSuccess(e -> sinkEvento.tryEmitNext(e)); // caso for cadastrado com sucesso vai emitir um aviso pro Sink, e dai o Sink vai avisar quem estiver "escutando" ele
	}
	
	@PutMapping(value = "/{id}")
	public Mono<EventoDTO> atulizarEvento(@PathVariable Long id, @RequestBody EventoDTO eventoDTO){
		return eventoService.atualizarEvento(id, eventoDTO);
	}
	
	@DeleteMapping(value = "/{id}")
	public Mono<Void> deletarId(@PathVariable Long id){
		return eventoService.deletarPorId(id);
	}
}
