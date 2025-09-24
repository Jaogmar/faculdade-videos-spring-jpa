package br.edu.faculdade.botuber.repository;

import br.edu.faculdade.botuber.entity.UsuarioEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {

    @Query("SELECT u FROM UsuarioEntity u JOIN u.perfis p JOIN p.visualizacoes v " +
           "GROUP BY u.id, u.nome, u.email, u.senha, u.dataCadastro " +
           "ORDER BY COUNT(v) DESC")
    List<UsuarioEntity> findUsuarioMaisAtivo(Pageable pageable);
}