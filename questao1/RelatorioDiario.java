package questao1;

public class RelatorioDiario extends Relatorio {

    @Override
    public void buscarDados() {
        System.out.println("buscando dados das ultimas 24h...");
    }

    @Override
    public void calcularIndicadores() {
        System.out.println("calculando metricas diarias...");
    }

    @Override
    public void montarSaida() {
        System.out.println("exportando relatorio diario em PDF.");
    }
}