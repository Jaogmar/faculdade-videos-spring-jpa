package br.edu.faculdade.botuber.dto;

import br.edu.faculdade.botuber.entity.CategoriaEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CategoriaDTO {
    
    private Integer id;
    private String nome;

    public CategoriaDTO(CategoriaEntity categoria) {
        this.id = categoria.getId();
        this.nome = categoria.getNome();
    }
}