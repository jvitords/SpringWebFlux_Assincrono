package com.meuprojeto.codechella.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.meuprojeto.codechella.entities.Evento;
import com.meuprojeto.codechella.entities.EventoDTO;
import com.meuprojeto.codechella.entities.TipoEventoEnum;

import reactor.core.publisher.Flux;

public interface EventoRepository extends ReactiveCrudRepository<Evento, Long>{

	Flux<Evento> findByTipo(String tipoEvento);

}
