package com.giovannepds7.crud_usuario.business;

import com.giovannepds7.crud_usuario.infrastructure.entities.Usuario;
import com.giovannepds7.crud_usuario.infrastructure.entities.dto.UsuarioRequestDTO;
import com.giovannepds7.crud_usuario.infrastructure.entities.dto.UsuarioResponseDTO;
import com.giovannepds7.crud_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioResponseDTO salvarUsuario(@RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = new Usuario();
        usuario.setNome(usuarioRequestDTO.getNome());
        usuario.setEmail(usuarioRequestDTO.getEmail());
        usuario.setSenha(passwordEncoder.encode(usuarioRequestDTO.getSenha()));

        Usuario usuarioSalvo = repository.saveAndFlush(usuario);

        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO();
        usuarioResponseDTO.setId(usuarioSalvo.getId());
        usuarioResponseDTO.setNome(usuarioSalvo.getNome());
        usuarioResponseDTO.setEmail(usuarioSalvo.getEmail());
        usuarioResponseDTO.setDataCadastro(usuarioSalvo.getDataCadastro());

        return usuarioResponseDTO;
    }

    public UsuarioResponseDTO buscarUsuarioPorId(Integer id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO();
        usuarioResponseDTO.setId(usuario.getId());
        usuarioResponseDTO.setNome(usuario.getNome());
        usuarioResponseDTO.setEmail(usuario.getEmail());
        usuarioResponseDTO.setDataCadastro(usuario.getDataCadastro());

        return usuarioResponseDTO;
    }

    public List<UsuarioResponseDTO> buscarTodosUsuarios() {
        List<Usuario> usuarios = repository.findAll();

        return usuarios.stream().map(usuario ->
                {
                    UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO();
                    usuarioResponseDTO.setId(usuario.getId());
                    usuarioResponseDTO.setNome(usuario.getNome());
                    usuarioResponseDTO.setEmail(usuario.getEmail());
                    usuarioResponseDTO.setDataCadastro(usuario.getDataCadastro());
                    return usuarioResponseDTO;
                }
        ).collect(Collectors.toList());
    }

    public void deletarPorId(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário com ID " + id + " não encontrado");
        }
    }

    public UsuarioResponseDTO atualizarUsuarioPorId(Integer id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );

        usuario.setNome(usuarioRequestDTO.getNome() != null ? usuarioRequestDTO.getNome() : usuario.getNome());
        usuario.setEmail(usuarioRequestDTO.getEmail() != null ? usuarioRequestDTO.getEmail() : usuario.getEmail());
        usuario.setSenha(usuarioRequestDTO.getSenha() != null ? passwordEncoder.encode(usuarioRequestDTO.getSenha()) : usuario.getSenha());

        Usuario usuarioSalvo = repository.saveAndFlush(usuario);

        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO();

        usuarioResponseDTO.setId(usuarioSalvo.getId());
        usuarioResponseDTO.setNome(usuarioSalvo.getNome());
        usuarioResponseDTO.setEmail(usuarioSalvo.getEmail());
        usuarioResponseDTO.setDataCadastro(usuarioSalvo.getDataCadastro());

        return usuarioResponseDTO;
    }
}