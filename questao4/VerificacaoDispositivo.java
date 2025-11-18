public class VerificacaoDispositivo extends VerificacaoFraude {

    @Override
    protected boolean executar(Transacao transacao) {
        System.out.println("[VerificacaoDispositivo] Checando dispositivo " + transacao.getDispositivoId());

        if (!transacao.isDispositivoReconhecido()) {
            System.out.println("Dispositivo nao reconhecido para este usuario.");
            return false;
        }

        return true;
    }

    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Dispositivo";
    }
}
