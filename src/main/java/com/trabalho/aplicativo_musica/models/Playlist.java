package com.trabalho.aplicativo_musica.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O nome da playlist é obrigatório.")
    @Size(min = 2, max = 50, message = "O nome da playlist deve ter entre 2 e 50 caracteres.")
    private String nome;
}
