package com.example.ExercicioPassword.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios", uniqueConstraints = {
        @UniqueConstraint(name = "uk_usuario_login", columnNames = "login"),
        @UniqueConstraint(name = "uk_usuario_email", columnNames = "email")
})
public class Usuario {

    public static final int LIMITE_TENTATIVAS_FALHAS = 3;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 50)
    private String login;

    @Column(nullable = false, length = 150)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_usuario", nullable = false, length = 20)
    private TipoUsuario tipoUsuario;

    @Column(name = "tentativas_falhas", nullable = false)
    private int tentativasFalhas = 0;

    @Column(nullable = false)
    private boolean bloqueado = false;

    public Usuario() {}

    public Usuario(String nome, String login, String email, String senha, TipoUsuario tipoUsuario) {
        this.nome = nome;
        this.login = login;
        this.email = email;
        this.senha = senha;
        this.tipoUsuario = tipoUsuario;
    }

    public void registrarFalha() {
        this.tentativasFalhas++;
        if (this.tentativasFalhas >= LIMITE_TENTATIVAS_FALHAS) {
            this.bloqueado = true;
        }
    }

    public void resetarFalhas() {
        this.tentativasFalhas = 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public TipoUsuario getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(TipoUsuario tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public int getTentativasFalhas() { return tentativasFalhas; }
    public void setTentativasFalhas(int v) { this.tentativasFalhas = v; }

    public boolean isBloqueado() { return bloqueado; }
    public void setBloqueado(boolean bloqueado) { this.bloqueado = bloqueado; }
}