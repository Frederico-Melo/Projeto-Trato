package br.com.trato.validacao;

public class ValidadorTamanhoMinimo implements Validador {

    private final int minimo;
    private final String mensagemErro;

    public ValidadorTamanhoMinimo(int minimo, String mensagemErro) {
        this.minimo = minimo;
        this.mensagemErro = mensagemErro;
    }

    @Override
    public boolean ehValido(String valor) {
        return valor != null && valor.length() >= minimo;
    }

    @Override
    public String getMensagemErro() {
        return mensagemErro;
    }
}

