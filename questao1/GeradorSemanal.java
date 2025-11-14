package questao1;

public class GeradorSemanal extends GeradorRelatorio {

    @Override
    public Relatorio criar() {
        return new RelatorioSemanal();
    }
}