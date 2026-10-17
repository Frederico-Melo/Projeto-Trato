
public class Prestador {
    private String nome;
    private double mediaAvaliacoes;
    private int servicosConcluidos;
    private int servicosAgendados;
    private boolean perfilVerificado;

    public Prestador(String nome, double mediaAvaliacoes,
                     int servicosConcluidos, int servicosAgendados,
                     boolean perfilVerificado) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }

        if (mediaAvaliacoes < 0 || mediaAvaliacoes > 10) {
            throw new IllegalArgumentException(
                "A média deve estar entre 0 e 10."
            );
        }

        if (servicosConcluidos < 0 || servicosAgendados < 0 ||
            servicosConcluidos > servicosAgendados) {
            throw new IllegalArgumentException(
                "A quantidade de serviços é inválida."
            );
        }

        this.nome = nome;
        this.mediaAvaliacoes = mediaAvaliacoes;
        this.servicosConcluidos = servicosConcluidos;
        this.servicosAgendados = servicosAgendados;
        this.perfilVerificado = perfilVerificado;
    }

    public String getNome() {
        return nome;
    }

    public double getMediaAvaliacoes() {
        return mediaAvaliacoes;
    }

    public int getServicosConcluidos() {
        return servicosConcluidos;
    }

    public int getServicosAgendados() {
        return servicosAgendados;
    }

    public boolean isPerfilVerificado() {
        return perfilVerificado;
    }
}
