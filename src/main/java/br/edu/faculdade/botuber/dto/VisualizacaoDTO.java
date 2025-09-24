package br.edu.faculdade.botuber.dto;

import br.edu.faculdade.botuber.entity.VisualizacaoEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class VisualizacaoDTO {
    
    private Integer id;
    private LocalDateTime dataHora;
    private Integer progresso;
    private PerfilDTO perfil;
    private VideoDTO video;

    public VisualizacaoDTO(VisualizacaoEntity visualizacao) {
        this.id = visualizacao.getId();
        this.dataHora = visualizacao.getDataHora();
        this.progresso = visualizacao.getProgresso();
        if (visualizacao.getPerfil() != null) {
            this.perfil = new PerfilDTO(visualizacao.getPerfil());
        }
        if (visualizacao.getVideo() != null) {
            this.video = new VideoDTO(visualizacao.getVideo());
        }
    }
}