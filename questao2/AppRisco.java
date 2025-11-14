package questao2;

public class AppRisco {

    public static void main(String[] args) {

        AvaliadorRisco avaliador = new AvaliadorRisco();

        avaliador.setMetodo(new RiscoAgressivo());
        System.out.println("Agressivo → " + avaliador.analisar(8500, 30000, 2200));

        avaliador.setMetodo(new RiscoModerado());
        System.out.println("Moderado  → " + avaliador.analisar(8500, 30000, 2200));

        avaliador.setMetodo(new RiscoConservador());
        System.out.println("Conservador → " + avaliador.analisar(8500, 30000, 2200));
    }
}