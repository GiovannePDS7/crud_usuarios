package com.giovannepds7.crud_usuario.infrastructure.entities.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UsuarioResponseDTO {
    private Integer id;
    private String nome;
    private String email;
    private LocalDateTime dataCadastro;
}
