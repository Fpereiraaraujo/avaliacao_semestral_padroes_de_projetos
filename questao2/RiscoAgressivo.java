package questao2;

public class RiscoAgressivo implements MetodoRisco {

    @Override
    public double calcular(double renda, double patrimonio, double gastos) {
        return renda * 0.7 + patrimonio * 0.2 - gastos * 0.1;
    }
}