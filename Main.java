public class Main {
    public static void main(String[] args) {
        Prestador prestador = new Prestador(
            "Carlos",
            9.0,
            18,
            20,
            true
        );

        double icp = CalculoICP.calcular(prestador);
        String classificacao = CalculoICP.classificar(icp);

        System.out.println("Nome: " + prestador.getNome());
        System.out.printf("ICP: %.2f/10%n", icp);
        System.out.println("Classificação: " + classificacao);
    }
}
