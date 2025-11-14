package questao1;

public abstract class GeradorRelatorio {

    public abstract Relatorio criar();


    public void executar() {
        Relatorio rel = criar();
        rel.gerarRelatorio();
    }
}