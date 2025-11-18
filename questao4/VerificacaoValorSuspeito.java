public class VerificacaoValorSuspeito extends VerificacaoFraude {

    private final double limiteAltoValor;

    public VerificacaoValorSuspeito(double limiteAltoValor) {
        this.limiteAltoValor = limiteAltoValor;
    }

    @Override
    protected boolean executar(Transacao transacao) {
        System.out.println("[VerificacaoValorSuspeito] Checando valor " + transacao.getValor());

        if (transacao.getValor() > limiteAltoValor) {
            System.out.println("Valor muito alto para aprovacao automatica.");
            return false;
        }
        return true;
    }

    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Valor Suspeito";
    }
}
