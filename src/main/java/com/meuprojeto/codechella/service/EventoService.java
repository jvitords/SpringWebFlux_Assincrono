package com.meuprojeto.codechella.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.meuprojeto.codechella.entities.Evento;
import com.meuprojeto.codechella.entities.EventoDTO;
import com.meuprojeto.codechella.entities.TipoEventoEnum;
import com.meuprojeto.codechella.repository.EventoRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EventoService {
	
	@Autowired
	private EventoRepository eventoRepository;
	
	public Flux<EventoDTO> obterTodos() {
		return eventoRepository.findAll().map(EventoDTO::toEventoDTO);
	}
	
	public Mono<EventoDTO> obterPorId(Long id){
		return eventoRepository.findById(id)
				.switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
				.map(EventoDTO::toEventoDTO);
	}
	
	public Mono<EventoDTO> adicionarEvento(EventoDTO eventoDTO){
		return eventoRepository.save(eventoDTO.toEntity(eventoDTO)).map(EventoDTO::toEventoDTO);
	}
	
	public Mono<EventoDTO> atualizarEvento(Long id, EventoDTO eventoDTO) {
	    return eventoRepository.findById(id)
	        .flatMap(eventoExistente -> {
	            // Atualiza as informações
	            eventoExistente.setTipoEvento(eventoDTO.tipoEvento());
	            eventoExistente.setNome(eventoDTO.nome());
	            eventoExistente.setData(eventoDTO.data());
	            eventoExistente.setDescricao(eventoDTO.descricao());

	            // Salva e retorna o DTO
	            return eventoRepository.save(eventoExistente);
	        })
	        .map(EventoDTO::toEventoDTO); // converte de volta para DTO
	}

	
	public Mono<Void> deletarPorId(Long id){
		return eventoRepository.findById(id).flatMap(eventoRepository::delete);
	}

	public Flux<EventoDTO> obterPorTipo(String tipo) {
		//TipoEventoEnum tipoEvento = TipoEventoEnum.valueOf(tipo.toUpperCase());
		return eventoRepository.findByTipo(tipo.toUpperCase()).map(EventoDTO::toEventoDTO);
	}
}
