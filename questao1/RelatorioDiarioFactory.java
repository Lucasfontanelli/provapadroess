public class RelatorioDiarioFactory extends RelatorioFactory {

    @Override
    protected RelatorioOperacional criarRelatorio() {
        return new RelatorioDiario();
    }
}
