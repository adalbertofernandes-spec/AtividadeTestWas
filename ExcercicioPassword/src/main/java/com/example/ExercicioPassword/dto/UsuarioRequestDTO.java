package com.example.ExercicioPassword.dto;

import com.example.ExercicioPassword.model.TipoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UsuarioRequestDTO {

    @NotBlank(message = "O nome completo é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    private String nome;

    @NotBlank(message = "O login de acesso é obrigatório.")
    @Size(min = 3, max = 50, message = "O login deve ter entre 3 e 50 caracteres.")
    private String login;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "O formato do e-mail informado é inválido.")
    private String email;

    @NotBlank(message = "A senha é obrigatória.")
    @Size(min = 10, max = 12, message = "A senha deve ter entre 10 e 12 caracteres.")
    private String senha;

    @NotNull(message = "O tipo de usuário é obrigatório.")
    private TipoUsuario tipo;

    public UsuarioRequestDTO() {}

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public TipoUsuario getTipo() { return tipo; }
    public void setTipo(TipoUsuario tipo) { this.tipo = tipo; }
}