package com.example.ExercicioPassword.controller;

import com.example.ExercicioPassword.dto.UsuarioRequestDTO;
import com.example.ExercicioPassword.dto.UsuarioResponseDTO;
import com.example.ExercicioPassword.model.Usuario;
import com.example.ExercicioPassword.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@Valid @RequestBody UsuarioRequestDTO request) {
        try {
            Usuario novoUsuario = new Usuario(
                    request.getNome(),
                    request.getLogin(),
                    request.getEmail(),
                    request.getSenha(),
                    request.getTipo()
            );
            Usuario salvo = service.cadastrar(novoUsuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioResponseDTO.de(salvo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro inesperado ao cadastrar usuário.");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String login, @RequestParam String senha) {
        try {
            Usuario autenticado = service.login(login, senha);
            return ResponseEntity.ok(UsuarioResponseDTO.de(autenticado));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}