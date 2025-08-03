package com.giovannepds7.crud_usuario.controller;

import com.giovannepds7.crud_usuario.business.UsuarioService;
import com.giovannepds7.crud_usuario.infrastructure.entities.dto.UsuarioRequestDTO;
import com.giovannepds7.crud_usuario.infrastructure.entities.dto.UsuarioResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/v1/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> inserirUsuario(@RequestBody UsuarioRequestDTO usuarioRequestDTO){
       return ResponseEntity.ok(usuarioService.salvarUsuario(usuarioRequestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuarioPorId(@PathVariable Integer id){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> buscarUsuarios(){
        List<UsuarioResponseDTO> usuarios = usuarioService.buscarTodosUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizarUsuarioPorId(@PathVariable Integer id, @RequestBody UsuarioRequestDTO usuarioRequestDTO){
        return ResponseEntity.ok(usuarioService.atualizarUsuarioPorId(id, usuarioRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioPorid(@PathVariable Integer id){
        usuarioService.deletarPorId(id);
        return ResponseEntity.ok().build();
    }
}
