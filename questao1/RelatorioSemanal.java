public class RelatorioSemanal implements RelatorioOperacional {

    @Override
    public void prepararDados() {
        System.out.println("[Semanal] Coletando dados agregados da semana (rotas, custos, SLA)...");
    }

    @Override
    public void gerarConteudo() {
        System.out.println("[Semanal] Priorizando metricas de tendencia, comparacao e consolidacao semanal...");
    }

    @Override
    public void formatar() {
        System.out.println("[Semanal] Gerando relatorio em formato Excel com abas por centro de distribuicao.");
    }

    @Override
    public String getNome() {
        return "Relatorio Semanal";
    }
}
