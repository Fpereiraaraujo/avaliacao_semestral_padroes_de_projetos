package questao2;

public class RiscoModerado implements MetodoRisco {

    @Override
    public double calcular(double renda, double patrimonio, double gastos) {
        return renda * 0.5 + patrimonio * 0.3 - gastos * 0.2;
    }
}