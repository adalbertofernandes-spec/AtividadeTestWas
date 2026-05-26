package com.example.ExercicioPassword.service;

import com.example.ExercicioPassword.model.Usuario;
import com.example.ExercicioPassword.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class UsuarioService {

    private static final int     TAMANHO_MIN    = 10;
    private static final int     TAMANHO_MAX    = 12;
    private static final Pattern REGRA_LETRA    = Pattern.compile(".*[a-zA-Z].*");
    private static final Pattern REGRA_NUMERO   = Pattern.compile(".*\\d.*");
    private static final Pattern REGRA_ESPECIAL = Pattern.compile(".*[!@#$%&*()].*");

    @Autowired
    private UsuarioRepository repository;

    public Usuario cadastrar(Usuario usuario) {
        if (repository.existsByLogin(usuario.getLogin())) {
            throw new IllegalArgumentException(
                    "O login '" + usuario.getLogin() + "' já está em uso.");
        }
        if (repository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException(
                    "O e-mail '" + usuario.getEmail() + "' já está cadastrado.");
        }
        boolean[] regras = avaliarRegras(usuario.getSenha());
        if (!todasAprovadas(regras)) {
            throw new IllegalArgumentException(mensagemRegraFalha(regras));
        }
        return repository.save(usuario);
    }

    public Usuario login(String login, String senha) {
        if (login == null || login.isBlank() || senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Usuário e senha são obrigatórios.");
        }
        Usuario usuario = repository.findByLogin(login.trim())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        if (usuario.isBloqueado()) {
            throw new RuntimeException(
                    "Conta bloqueada por excesso de tentativas inválidas. Contate o suporte.");
        }
        if (!usuario.getSenha().equals(senha)) {
            usuario.registrarFalha();
            repository.save(usuario);
            if (usuario.isBloqueado()) {
                throw new RuntimeException(
                        "Senha inválida. Conta bloqueada por excesso de tentativas.");
            }
            int restantes = Usuario.LIMITE_TENTATIVAS_FALHAS - usuario.getTentativasFalhas();
            throw new RuntimeException(
                    "Senha inválida. Tentativa(s) restante(s): " + restantes + ".");
        }
        usuario.resetarFalhas();
        return repository.save(usuario);
    }

    public boolean[] avaliarRegras(String senha) {
        if (senha == null) senha = "";
        return new boolean[]{
                senha.length() >= TAMANHO_MIN && senha.length() <= TAMANHO_MAX,
                REGRA_LETRA.matcher(senha).matches(),
                REGRA_NUMERO.matcher(senha).matches(),
                REGRA_ESPECIAL.matcher(senha).matches()
        };
    }

    public boolean todasAprovadas(boolean[] regras) {
        for (boolean r : regras) if (!r) return false;
        return true;
    }

    public boolean validarForcaSenha(String senha) {
        return todasAprovadas(avaliarRegras(senha));
    }

    public String mensagemRegraFalha(boolean[] regras) {
        if (!regras[0]) return "A senha deve ter entre " + TAMANHO_MIN + " e " + TAMANHO_MAX + " caracteres.";
        if (!regras[1]) return "A senha deve conter pelo menos uma letra (a–z ou A–Z).";
        if (!regras[2]) return "A senha deve conter pelo menos um número (0–9).";
        if (!regras[3]) return "A senha deve conter pelo menos um caractere especial: !@#$%&*()";
        return "Senha válida.";
    }
}