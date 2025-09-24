package br.edu.faculdade.botuber.dto;

import br.edu.faculdade.botuber.entity.AvaliacaoEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AvaliacaoDTO {
    
    private Integer id;
    private Integer nota;
    private String comentario;
    private PerfilDTO perfil;
    private VideoDTO video;

    public AvaliacaoDTO(AvaliacaoEntity avaliacao) {
        this.id = avaliacao.getId();
        this.nota = avaliacao.getNota();
        this.comentario = avaliacao.getComentario();
        if (avaliacao.getPerfil() != null) {
            this.perfil = new PerfilDTO(avaliacao.getPerfil());
        }
        if (avaliacao.getVideo() != null) {
            this.video = new VideoDTO(avaliacao.getVideo());
        }
    }
}