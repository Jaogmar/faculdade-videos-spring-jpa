package br.edu.faculdade.botuber.repository;

import br.edu.faculdade.botuber.entity.VideoEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<VideoEntity, Integer> {

    List<VideoEntity> findByTituloContainingIgnoreCaseOrderByTituloAsc(String titulo);

    List<VideoEntity> findByCategoriaIdOrderByTituloAsc(Integer categoriaId);

    @Query("SELECT v FROM VideoEntity v LEFT JOIN v.avaliacoes a " +
           "GROUP BY v.id, v.titulo, v.descricao, v.duracao, v.categoria " +
           "ORDER BY AVG(CAST(a.nota AS double)) DESC")
    List<VideoEntity> findTop10VideosMelhorAvaliados(Pageable pageable);

    @Query("SELECT v FROM VideoEntity v LEFT JOIN v.visualizacoes vis " +
           "GROUP BY v.id, v.titulo, v.descricao, v.duracao, v.categoria " +
           "ORDER BY COUNT(vis) DESC")
    List<VideoEntity> findTop10VideosMaisAssistidos(Pageable pageable);
}