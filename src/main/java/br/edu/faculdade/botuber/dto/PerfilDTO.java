package br.edu.faculdade.botuber.dto;

import br.edu.faculdade.botuber.entity.PerfilEntity;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Getter
@NoArgsConstructor
public class PerfilDTO {
    
    private Integer id;
    private String nomePerfil;
    private UsuarioDTO usuario;

    public PerfilDTO(PerfilEntity perfil) {
        this.id = perfil.getId();
        this.nomePerfil = perfil.getNomePerfil();
        if (perfil.getUsuario() != null) {
            this.usuario = new UsuarioDTO(perfil.getUsuario());
        }
    }
}