public class RelatorioDiario implements RelatorioOperacional {

    @Override
    public void prepararDados() {
        System.out.println("[Diario] Coletando dados das ultimas 24 horas...");
    }

    @Override
    public void gerarConteudo() {
        System.out.println("[Diario] Priorizando metricas de produtividade e desempenho diario...");
    }

    @Override
    public void formatar() {
        System.out.println("[Diario] Gerando relatorio em formato PDF compacto.");
    }

    @Override
    public String getNome() {
        return "Relatorio Diario";
    }
}
