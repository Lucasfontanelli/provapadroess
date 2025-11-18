public class VerificacaoGeolocalizacao extends VerificacaoFraude {

    @Override
    protected boolean executar(Transacao transacao) {
        System.out.println("[VerificacaoGeolocalizacao] Checando origem/destino: "
                + transacao.getPaisOrigem() + " -> " + transacao.getPaisDestino());

        if (!transacao.getPaisOrigem().equalsIgnoreCase(transacao.getPaisDestino())
                && "ALTO_RISCO".equalsIgnoreCase(transacao.getPaisDestino())) {
            System.out.println("Destino classificado como alto risco.");
            return false;
        }

        return true;
    }

    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Geolocalizacao";
    }
}
