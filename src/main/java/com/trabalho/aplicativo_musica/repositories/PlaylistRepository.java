package com.trabalho.aplicativo_musica.repositories;

import com.trabalho.aplicativo_musica.models.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaylistRepository extends JpaRepository<Playlist, Integer> {
}
