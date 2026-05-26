package com.example.ExercicioPassword.model;

public enum TipoUsuario {

    ADMIN("Administrador", 3),
    GERENTE("Gerente", 2),
    CLIENTE("Cliente", 1);

    private final String descricao;
    private final int nivelPrivilegio;

    TipoUsuario(String descricao, int nivelPrivilegio) {
        this.descricao = descricao;
        this.nivelPrivilegio = nivelPrivilegio;
    }

    public String getDescricao() { return descricao; }
    public int getNivelPrivilegio() { return nivelPrivilegio; }
}