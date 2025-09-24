package br.edu.faculdade.botuber.services;

import br.edu.faculdade.botuber.dto.VideoDTO;
import br.edu.faculdade.botuber.entity.VideoEntity;
import br.edu.faculdade.botuber.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;

    public List<VideoDTO> buscarVideosPorTitulo(String titulo) {
        List<VideoEntity> videos = videoRepository.findByTituloContainingIgnoreCaseOrderByTituloAsc(titulo);
        return videos.stream()
                .map(VideoDTO::new)
                .collect(Collectors.toList());
    }

    public List<VideoDTO> buscarVideosPorCategoria(Integer categoriaId) {
        List<VideoEntity> videos = videoRepository.findByCategoriaIdOrderByTituloAsc(categoriaId);
        return videos.stream()
                .map(VideoDTO::new)
                .collect(Collectors.toList());
    }

    public List<VideoDTO> buscarTop10VideosMelhorAvaliados() {
        Pageable top10 = PageRequest.of(0, 10);
        List<VideoEntity> videos = videoRepository.findTop10VideosMelhorAvaliados(top10);
        return videos.stream()
                .map(VideoDTO::new)
                .collect(Collectors.toList());
    }

    public List<VideoDTO> buscarTop10VideosMaisAssistidos() {
        Pageable top10 = PageRequest.of(0, 10);
        List<VideoEntity> videos = videoRepository.findTop10VideosMaisAssistidos(top10);
        return videos.stream()
                .map(VideoDTO::new)
                .collect(Collectors.toList());
    }

    public List<VideoDTO> buscarVideosMelhorAvaliados(int limite) {
        Pageable pageable = PageRequest.of(0, limite);
        List<VideoEntity> videos = videoRepository.findTop10VideosMelhorAvaliados(pageable);
        return videos.stream()
                .map(VideoDTO::new)
                .collect(Collectors.toList());
    }

    public List<VideoDTO> buscarVideosMaisAssistidos(int limite) {
        Pageable pageable = PageRequest.of(0, limite);
        List<VideoEntity> videos = videoRepository.findTop10VideosMaisAssistidos(pageable);
        return videos.stream()
                .map(VideoDTO::new)
                .collect(Collectors.toList());
    }
}