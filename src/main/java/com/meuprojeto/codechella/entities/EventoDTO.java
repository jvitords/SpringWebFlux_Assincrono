package com.meuprojeto.codechella.entities;

import java.time.LocalDate;

public record EventoDTO(Long id, TipoEventoEnum tipoEvento, String nome, LocalDate data, String descricao) {
	
	public static EventoDTO toEventoDTO(Evento evento) {
		return new EventoDTO(evento.getId(), evento.getTipoEvento(), evento.getNome(), evento.getData(), evento.getDescricao());
	}
	
	public static Evento toEntity(EventoDTO eventoDTO) {
		Evento evento = new Evento();
		evento.setId(eventoDTO.id);
		evento.setTipoEvento(eventoDTO.tipoEvento());
		evento.setNome(eventoDTO.nome());
		evento.setData(eventoDTO.data());
		evento.setDescricao(eventoDTO.descricao());
		return evento;
	}
}
