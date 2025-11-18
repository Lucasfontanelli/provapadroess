public abstract class VerificacaoFraude {

    private VerificacaoFraude proximo;

    public VerificacaoFraude definirProximo(VerificacaoFraude proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public boolean verificar(Transacao transacao) {
        if (!executar(transacao)) {
            System.out.println("Transacao " + transacao.getId()
                    + " barrada em: " + getNomeVerificacao());
            return false;
        }
        if (proximo == null) {
            return true;
        }
        return proximo.verificar(transacao);
    }

    protected abstract boolean executar(Transacao transacao);

    protected abstract String getNomeVerificacao();
}
