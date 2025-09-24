package br.edu.faculdade.botuber.services;

import br.edu.faculdade.botuber.dto.UsuarioDTO;
import br.edu.faculdade.botuber.entity.UsuarioEntity;
import br.edu.faculdade.botuber.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Optional<UsuarioDTO> buscarUsuarioMaisAtivo() {
        Pageable primeiro = PageRequest.of(0, 1);
        List<UsuarioEntity> usuarios = usuarioRepository.findUsuarioMaisAtivo(primeiro);
        
        return usuarios.isEmpty() ? Optional.empty() : Optional.of(new UsuarioDTO(usuarios.get(0)));
    }

    public List<UsuarioDTO> buscarUsuariosMaisAtivos(int limite) {
        Pageable pageable = PageRequest.of(0, limite);
        List<UsuarioEntity> usuarios = usuarioRepository.findUsuarioMaisAtivo(pageable);
        return usuarios.stream()
                .map(UsuarioDTO::new)
                .collect(Collectors.toList());
    }

    public List<UsuarioDTO> buscarTop10UsuariosMaisAtivos() {
        return buscarUsuariosMaisAtivos(10);
    }

    public List<UsuarioDTO> buscarTop5UsuariosMaisAtivos() {
        return buscarUsuariosMaisAtivos(5);
    }
}