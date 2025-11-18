public class RelatorioSemanalFactory extends RelatorioFactory {

    @Override
    protected RelatorioOperacional criarRelatorio() {
        return new RelatorioSemanal();
    }
}
