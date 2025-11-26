package com.trabalho.aplicativo_musica.repositories;

import com.trabalho.aplicativo_musica.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
