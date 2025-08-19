package com.meuprojeto.codechella.entities;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "eventos")
public class Evento {
	
	@Id
	private Long id;
	private TipoEventoEnum tipo;
	private String nome;
	private LocalDate data;
	private String descricao;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public TipoEventoEnum getTipoEvento() {
		return tipo;
	}
	public void setTipoEvento(TipoEventoEnum tipoEvento) {
		this.tipo = tipoEvento;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public LocalDate getData() {
		return data;
	}
	public void setData(LocalDate data) {
		this.data = data;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

}
