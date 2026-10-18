package br.com.trato.servico;

import br.com.trato.io.Console;
import br.com.trato.modelo.Usuario;
import br.com.trato.validacao.Validador;
import br.com.trato.validacao.ValidadorEmail;
import br.com.trato.validacao.ValidadorTamanhoMinimo;

public class CadastroUsuarioService {

    private final Console console;

    private final Validador validadorNome =
            new ValidadorTamanhoMinimo(3, "Minimo 3 caracteres.");
    private final Validador validadorSenha =
            new ValidadorTamanhoMinimo(6, "Minimo 6 caracteres.");
    private final Validador validadorEmail =
            new ValidadorEmail();
    private final Validador validadorTelefone =
            new ValidadorTamanhoMinimo(8, "Minimo 8 digitos.");

    public CadastroUsuarioService(Console console) {
        this.console = console;
    }

    public Usuario cadastrar() {
        String nome = console.lerValidado("Nome/Usuario: ", validadorNome);

        String senha = console.lerValidado("Senha: ", validadorSenha);
        console.lerConfirmacao("Confirme a senha: ", senha, "Senhas nao coincidem.");

        String email = console.lerValidado("E-mail: ", validadorEmail);
        console.lerConfirmacao("Confirme o e-mail: ", email, "E-mails nao coincidem.");

        String telefone = console.lerValidado("Telefone: ", validadorTelefone);

        return new Usuario(nome, senha, email, telefone);
    }
}