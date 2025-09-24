package br.edu.faculdade.botuber.dto;

import br.edu.faculdade.botuber.entity.UsuarioEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class UsuarioDTO {
    
    private Integer id;
    private String nome;
    private String email;
    private LocalDateTime dataCadastro;

    public UsuarioDTO(UsuarioEntity usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
        this.dataCadastro = usuario.getDataCadastro();
    }
}
