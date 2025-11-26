package com.trabalho.aplicativo_musica.repositories;

import com.trabalho.aplicativo_musica.models.Musica;
import com.trabalho.aplicativo_musica.models.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaRepository extends JpaRepository<Musica, Integer> {
    List<Musica> findByGenero(Genero genero);
}
