//PADRÃO UTILIZADO : Chain of Responsibility

public class MainQuestao4 {

    public static void main(String[] args) {

        VerificacaoFraude cadeia = new VerificacaoValorSuspeito(10000.0);
        cadeia
            .definirProximo(new VerificacaoGeolocalizacao())
            .definirProximo(new VerificacaoHistoricoUsuario(50))
            .definirProximo(new VerificacaoDispositivo());

        ProcessadorAntifraude processador = new ProcessadorAntifraude(cadeia);

        Transacao t1 = new Transacao(
                "TX-001",
                5000.0,
                "BR",
                "BR",
                "user123",
                80,
                "device-001",
                true
        );

        Transacao t2 = new Transacao(
                "TX-002",
                15000.0,
                "BR",
                "BR",
                "user123",
                80,
                "device-001",
                true
        );

        Transacao t3 = new Transacao(
                "TX-003",
                3000.0,
                "BR",
                "ALTO_RISCO",
                "user999",
                40,
                "device-xyz",
                false
        );

        processador.processar(t1);
        processador.processar(t2);
        processador.processar(t3);
    }
}
