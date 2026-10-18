package br.com.trato.app;

import br.com.trato.io.Console;
import br.com.trato.modelo.Usuario;
import br.com.trato.servico.CadastroUsuarioService;

public class Main {

    public static void main(String[] args) {
        Console console = new Console();
        CadastroUsuarioService servico = new CadastroUsuarioService(console);

        console.exibir("\n=== TRATO - Cadastro ===\n");

        Usuario usuario = servico.cadastrar();

        console.exibir("\n--- Cadastro realizado! ---");
        console.exibir("Usuario : " + usuario.getNome());
        console.exibir("E-mail  : " + usuario.getEmail());
        console.exibir("Telefone: " + usuario.getTelefone());
    }
}