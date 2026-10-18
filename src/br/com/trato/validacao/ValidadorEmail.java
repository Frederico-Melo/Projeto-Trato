package br.com.trato.validacao;

public class ValidadorEmail implements Validador {

    @Override
    public boolean ehValido(String valor) {
        if (valor == null) {
            return false;
        }
        int posicaoArroba = valor.indexOf('@');
        return posicaoArroba > 0 && valor.indexOf('.', posicaoArroba) != -1;
    }

    @Override
    public String getMensagemErro() {
        return "E-mail inválido.";
    }
}
