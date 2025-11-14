package questao2;

public class RiscoConservador implements MetodoRisco {

    @Override
    public double calcular(double renda, double patrimonio, double gastos) {
        return renda * 0.3 + patrimonio * 0.5 - gastos * 0.4;
    }
}