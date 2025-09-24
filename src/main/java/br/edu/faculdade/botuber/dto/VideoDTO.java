package br.edu.faculdade.botuber.dto;

import br.edu.faculdade.botuber.entity.VideoEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VideoDTO {
    
    private Integer id;
    private String titulo;
    private String descricao;
    private Integer duracao;
    private CategoriaDTO categoria;

    public VideoDTO(VideoEntity video) {
        this.id = video.getId();
        this.titulo = video.getTitulo();
        this.descricao = video.getDescricao();
        this.duracao = video.getDuracao();
        if (video.getCategoria() != null) {
            this.categoria = new CategoriaDTO(video.getCategoria());
        }
    }
}
