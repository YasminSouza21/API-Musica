package com.trabalho.aplicativo_musica.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O nome da música é obrigatório.")
    @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres.")
    private String nome;

    @NotBlank(message = "O autor é obrigatório.")
    @Size(min = 2, max = 100, message = "O autor deve ter entre 2 e 100 caracteres.")
    private String autor;

    @NotNull(message = "O gênero é obrigatório.")
    @Enumerated(EnumType.STRING)
    private Genero genero;

    private boolean favorito = false;
}
