package br.edu.faculdade.botuber.controller;

import br.edu.faculdade.botuber.dto.VideoDTO;
import br.edu.faculdade.botuber.services.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @GetMapping("/buscar")
    public ResponseEntity<List<VideoDTO>> buscarVideosPorTitulo(
            @RequestParam String titulo) {

        List<VideoDTO> videos = videoService.buscarVideosPorTitulo(titulo);
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<VideoDTO>> buscarVideosPorCategoria(
            @PathVariable Integer categoriaId) {

        List<VideoDTO> videos = videoService.buscarVideosPorCategoria(categoriaId);
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/mais-bem-avaliados")
    public ResponseEntity<List<VideoDTO>> buscarTop10VideosMelhorAvaliados() {
        List<VideoDTO> videos = videoService.buscarTop10VideosMelhorAvaliados();
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/mais-assistidos")
    public ResponseEntity<List<VideoDTO>> buscarTop10VideosMaisAssistidos() {
        List<VideoDTO> videos = videoService.buscarTop10VideosMaisAssistidos();
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/mais-bem-avaliados/{limite}")
    public ResponseEntity<List<VideoDTO>> buscarVideosMelhorAvaliados(
            @PathVariable int limite) {

        if (limite <= 0 || limite > 100) {
            return ResponseEntity.badRequest().build();
        }

        List<VideoDTO> videos = videoService.buscarVideosMelhorAvaliados(limite);
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/mais-assistidos/{limite}")
    public ResponseEntity<List<VideoDTO>> buscarVideosMaisAssistidos(
            @PathVariable int limite) {

        if (limite <= 0 || limite > 100) {
            return ResponseEntity.badRequest().build();
        }

        List<VideoDTO> videos = videoService.buscarVideosMaisAssistidos(limite);
        return ResponseEntity.ok(videos);
    }
}