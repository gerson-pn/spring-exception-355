package com.fatec.caderneta.modelo.dto;

import lombok.*;

@Data
public class EventoDTO {
	private Long id;
    private String nome;
    private CalendarioDTO calendario;
}