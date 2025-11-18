public abstract class RelatorioFactory {

    protected abstract RelatorioOperacional criarRelatorio();

    public void gerarRelatorio() {
        RelatorioOperacional relatorio = criarRelatorio();
        System.out.println("=== Gerando " + relatorio.getNome() + " ===");
        relatorio.executar();
        System.out.println("=== Fim do " + relatorio.getNome() + " ===");
        System.out.println();
    }
}
