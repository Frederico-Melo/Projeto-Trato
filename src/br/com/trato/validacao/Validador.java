package br.com.trato.validacao;

public interface Validador {

    boolean ehValido(String valor);

    String getMensagemErro();
}