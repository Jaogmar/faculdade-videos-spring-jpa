package br.edu.faculdade.botuber.controller;

import br.edu.faculdade.botuber.dto.UsuarioDTO;
import br.edu.faculdade.botuber.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/mais-ativo")
    public ResponseEntity<UsuarioDTO> buscarUsuarioMaisAtivo() {
        Optional<UsuarioDTO> usuario = usuarioService.buscarUsuarioMaisAtivo();

        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @GetMapping("/mais-ativos/top-10")
    public ResponseEntity<List<UsuarioDTO>> buscarTop10UsuariosMaisAtivos() {
        List<UsuarioDTO> usuarios = usuarioService.buscarTop10UsuariosMaisAtivos();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/mais-ativos/top-5")
    public ResponseEntity<List<UsuarioDTO>> buscarTop5UsuariosMaisAtivos() {
        List<UsuarioDTO> usuarios = usuarioService.buscarTop5UsuariosMaisAtivos();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/mais-ativos/top/{limite}")
    public ResponseEntity<List<UsuarioDTO>> buscarUsuariosMaisAtivos(
            @PathVariable int limite) {

        if (limite <= 0 || limite > 100) {
            return ResponseEntity.badRequest().build();
        }

        List<UsuarioDTO> usuarios = usuarioService.buscarUsuariosMaisAtivos(limite);
        return ResponseEntity.ok(usuarios);
    }
}