package questao1;

public abstract class Relatorio {

    public abstract void buscarDados();
    public abstract void calcularIndicadores();
    public abstract void montarSaida();

    public void gerarRelatorio() {
        buscarDados();
        calcularIndicadores();
        montarSaida();
        System.out.println("Relatorio gerado!\n");
    }
}