package com.giovannepds7.crud_usuario.infrastructure.entities.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRequestDTO {
    private String nome;
    private String email;
    private String senha;
}
