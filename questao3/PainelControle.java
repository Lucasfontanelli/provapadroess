public class PainelControle implements ObservadorSensor {

    private final String nomePainel;

    public PainelControle(String nomePainel) {
        this.nomePainel = nomePainel;
    }

    @Override
    public void atualizar(DadosLeitura dados) {
        System.out.println("[" + nomePainel + "] Atualizando painel para regiao " + dados.getRegiao());
        System.out.println("Temperatura: " + dados.getTemperatura() + " °C");
        System.out.println("Umidade: " + dados.getUmidade() + " %");
        System.out.println("Indice de poluicao: " + dados.getIndicePoluicao());
        System.out.println("Momento: " + dados.getMomentoLeitura());
        System.out.println("--------------------------------");
    }
}
