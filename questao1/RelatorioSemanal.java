package questao1;

public class RelatorioSemanal extends Relatorio {

    @Override
    public void buscarDados() {
        System.out.println("carregando dados consolidados da semana...");
    }

    @Override
    public void calcularIndicadores() {
        System.out.println("gerando indicadores semanais...");
    }

    @Override
    public void montarSaida() {
        System.out.println("exportando relatorio semanal em excel.");
    }
}