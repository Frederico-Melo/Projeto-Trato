
public class CalculoICP {

    public static double calcular(Prestador prestador) {
        double ma = prestador.getMediaAvaliacoes();

        double tc = 0;
        if (prestador.getServicosAgendados() > 0) {
            tc = (double) prestador.getServicosConcluidos()
                    / prestador.getServicosAgendados() * 10;
        }

        double vp = prestador.isPerfilVerificado() ? 10 : 0;

        return (ma * 0.50) + (tc * 0.40) + (vp * 0.10);
    }

    public static String classificar(double icp) {
        if (icp >= 9.0) {
            return "Excelente";
        } else if (icp >= 7.5) {
            return "Bom";
        } else if (icp >= 5.0) {
            return "Regular";
        } else {
            return "Baixo";
        }
    }
}
