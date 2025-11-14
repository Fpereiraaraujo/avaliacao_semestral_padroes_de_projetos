package questao1;

public class GeradorDiario extends GeradorRelatorio {

    @Override
    public Relatorio criar() {
        return new RelatorioDiario();
    }
}