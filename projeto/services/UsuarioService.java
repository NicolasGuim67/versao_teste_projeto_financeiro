package com.logica.financeira.services;

import com.logica.financeira.dtos.mapper.UsuarioDTOMapper;
import com.logica.financeira.dtos.response.UsuarioDTO;
import com.logica.financeira.entities.Usuario;
import com.logica.financeira.exceptions.ResourceNotFoundException;
import com.logica.financeira.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioDTOMapper usuarioDTOMapper;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          UsuarioDTOMapper usuarioDTOMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioDTOMapper = usuarioDTOMapper;
    }

    public UsuarioDTO findByIdDTO(Long id) {
        return usuarioRepository.findById(id)
                .map(usuarioDTOMapper)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + id));
    }

    public List<UsuarioDTO> findAllDTO() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioDTOMapper)
                .collect(Collectors.toList());
    }

    public Usuario create(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + id));
    }

    public Usuario update(Long id, Usuario usuarioDetails) {
        Usuario usuario = findById(id);
        usuario.setNome(usuarioDetails.getNome());
        usuario.setSaldoAtual(usuarioDetails.getSaldoAtual());
        return usuarioRepository.save(usuario);
    }

    public void delete(Long id) {
        usuarioRepository.deleteById(id);
    }
}
