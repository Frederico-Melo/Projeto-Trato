package br.com.trato.io;

import br.com.trato.validacao.Validador;

import java.util.Scanner;

public class Console {

    private final Scanner scanner;

    public Console() {
        this.scanner = new Scanner(System.in);
    }

    public void exibir(String mensagem) {
        System.out.println(mensagem);
    }

    public String ler(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public String lerValidado(String prompt, Validador validador) {
        String valor;
        do {
            valor = ler(prompt);
            if (!validador.ehValido(valor)) {
                exibir("  " + validador.getMensagemErro());
            }
        } while (!validador.ehValido(valor));
        return valor;
    }

    public String lerConfirmacao(String prompt, String original, String mensagemErro) {
        String valor;
        do {
            valor = ler(prompt);
            if (!original.equals(valor)) {
                exibir("  " + mensagemErro);
            }
        } while (!original.equals(valor));
        return valor;
    }
}