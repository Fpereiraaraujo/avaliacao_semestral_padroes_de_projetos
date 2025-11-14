package questao2;

public class AvaliadorRisco {

    private MetodoRisco metodo;

    public void setMetodo(MetodoRisco metodo) {
        this.metodo = metodo;
    }

    public double analisar(double renda, double patrimonio, double gastos) {
        if (metodo == null) {
            throw new IllegalStateException("nenhum metodo de risco selecionado.");
        }
        return metodo.calcular(renda, patrimonio, gastos);
    }
}