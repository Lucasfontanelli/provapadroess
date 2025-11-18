public class ModuloAlertas implements ObservadorSensor {

    private final double limiteTemperatura;
    private final double limitePoluicao;

    public ModuloAlertas(double limiteTemperatura, double limitePoluicao) {
        this.limiteTemperatura = limiteTemperatura;
        this.limitePoluicao = limitePoluicao;
    }

    @Override
    public void atualizar(DadosLeitura dados) {
        System.out.println("[ModuloAlertas] Verificando alertas para regiao " + dados.getRegiao());

        boolean alertaDisparado = false;

        if (dados.getTemperatura() > limiteTemperatura) {
            System.out.println("ALERTA: Temperatura acima do limite! Valor: " + dados.getTemperatura());
            alertaDisparado = true;
        }

        if (dados.getIndicePoluicao() > limitePoluicao) {
            System.out.println("ALERTA: Indice de poluicao acima do limite! Valor: " + dados.getIndicePoluicao());
            alertaDisparado = true;
        }

        if (!alertaDisparado) {
            System.out.println("Nenhum alerta critico detectado.");
        }

        System.out.println("--------------------------------");
    }
}
