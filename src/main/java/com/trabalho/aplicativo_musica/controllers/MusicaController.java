package com.trabalho.aplicativo_musica.controllers;

import com.trabalho.aplicativo_musica.models.Genero;
import com.trabalho.aplicativo_musica.models.Musica;
import com.trabalho.aplicativo_musica.repositories.MusicaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicas")
public class MusicaController {

    private final MusicaRepository repository;

    public MusicaController(MusicaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Musica> listar(@RequestParam(required = false) Genero genero) {
        if (genero != null) return repository.findByGenero(genero);
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Musica> buscarPorId(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody Musica musica) {
        return ResponseEntity.ok(repository.save(musica));
    }

    @PatchMapping("/favorito/{id}")
    public ResponseEntity<Musica> favoritar(@PathVariable Integer id) {
        return repository.findById(id)
                .map(m -> {
                    m.setFavorito(!m.isFavorito());
                    return ResponseEntity.ok(repository.save(m));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable Integer id,
            @Valid @RequestBody Musica nova
    ) {
        return repository.findById(id)
                .map(m -> {
                    m.setNome(nova.getNome());
                    m.setAutor(nova.getAutor());
                    m.setGenero(nova.getGenero());
                    return ResponseEntity.ok(repository.save(m));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public void deletarTodas() {
        repository.deleteAll();
    }
}
