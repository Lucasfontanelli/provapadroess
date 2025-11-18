public class ProcessadorAntifraude {

    private final VerificacaoFraude cadeiaVerificacoes;

    public ProcessadorAntifraude(VerificacaoFraude cadeiaVerificacoes) {
        this.cadeiaVerificacoes = cadeiaVerificacoes;
    }

    public boolean processar(Transacao transacao) {
        System.out.println("=== Iniciando analise antifraude da transacao " + transacao.getId() + " ===");
        boolean aprovada = cadeiaVerificacoes.verificar(transacao);
        if (aprovada) {
            System.out.println("Transacao " + transacao.getId() + " APROVADA.");
        } else {
            System.out.println("Transacao " + transacao.getId() + " REPROVADA.");
        }
        System.out.println("==============================================");
        System.out.println();
        return aprovada;
    }
}
