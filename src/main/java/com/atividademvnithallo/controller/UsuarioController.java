package com.atividademvnithallo.controller;

import com.atividademvnithallo.model.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private int ID = 0;
    private List<Usuario> usuarios = new ArrayList<>();

    // POST - Cria novo usuário
    @PostMapping
    public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuario) {
        usuario.setId(++ID);
        usuarios.add(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    // GET - Retorna todos os usuários
    @GetMapping
    public ResponseEntity<List<Usuario>> getUsuarios() {
        if (usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(usuarios);
    }

    // GET - Busca usuário pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioPorId(@PathVariable("id") int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return ResponseEntity.ok(usuario);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // GET - Simula filtro por nome
    @GetMapping("/filtro")
    public ResponseEntity<List<Usuario>> filtrarUsuariosPorNome(@RequestParam("nome") String nome) {
        List<Usuario> filtrados = new ArrayList<>();
        for (Usuario usuario : usuarios) {
            if (usuario.getNome() != null && usuario.getNome().toLowerCase().contains(nome.toLowerCase())) {
                filtrados.add(usuario);
            }
        }

        if (filtrados.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(filtrados);
    }

    // DELETE - Remove usuário por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioPorId(@PathVariable("id") int id) {
        Usuario usuarioDelecao = null;
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                usuarioDelecao = usuario;
                break;
            }
        }

        if (usuarioDelecao != null) {
            usuarios.remove(usuarioDelecao);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
