package com.example.ExercicioPassword.dto;

import com.example.ExercicioPassword.model.TipoUsuario;
import com.example.ExercicioPassword.model.Usuario;

public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String login;
    private String email;
    private TipoUsuario tipo;
    private String descricaoPerfil;
    private boolean contaBloqueada;

    public UsuarioResponseDTO() {}

    private UsuarioResponseDTO(Usuario usuario) {
        this.id              = usuario.getId();
        this.nome            = usuario.getNome();
        this.login           = usuario.getLogin();
        this.email           = usuario.getEmail();
        this.tipo            = usuario.getTipoUsuario();
        this.descricaoPerfil = usuario.getTipoUsuario().getDescricao();
        this.contaBloqueada  = usuario.isBloqueado();
    }

    public static UsuarioResponseDTO de(Usuario usuario) {
        return new UsuarioResponseDTO(usuario);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public TipoUsuario getTipo() { return tipo; }
    public void setTipo(TipoUsuario tipo) { this.tipo = tipo; }

    public String getDescricaoPerfil() { return descricaoPerfil; }
    public void setDescricaoPerfil(String d) { this.descricaoPerfil = d; }

    public boolean isContaBloqueada() { return contaBloqueada; }
    public void setContaBloqueada(boolean b) { this.contaBloqueada = b; }
}