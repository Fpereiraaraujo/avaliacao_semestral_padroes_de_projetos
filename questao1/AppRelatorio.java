package questao1;

public class AppRelatorio {
    static void main(String[] args) {

        GeradorRelatorio diario = new GeradorDiario();
        GeradorRelatorio semanal = new GeradorSemanal();

        System.out.println("**** relatorio diario ****");
        diario.executar();

        System.out.println("**** relatorio semanal ****");
        semanal.executar();
    }
}