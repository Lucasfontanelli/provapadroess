public class VerificacaoHistoricoUsuario extends VerificacaoFraude {

    private final int limiteMinimoScore;

    public VerificacaoHistoricoUsuario(int limiteMinimoScore) {
        this.limiteMinimoScore = limiteMinimoScore;
    }

    @Override
    protected boolean executar(Transacao transacao) {
        System.out.println("[VerificacaoHistoricoUsuario] Checando score historico usuario "
                + transacao.getUsuarioId() + ": " + transacao.getScoreHistorico());

        if (transacao.getScoreHistorico() < limiteMinimoScore) {
            System.out.println("Historico do usuario considerado de alto risco.");
            return false;
        }
        return true;
    }

    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Historico do Usuario";
    }
}
