//PADRÃO UTILIZADO : Observer

public class MainQuestao3 {

    public static void main(String[] args) {

        SensorAmbientalConcreto sensorCentro = new SensorAmbientalConcreto("Centro");
        SensorAmbientalConcreto sensorZonaIndustrial = new SensorAmbientalConcreto("Zona Industrial");

        PainelControle painelPrincipal = new PainelControle("Painel Principal");
        ModuloAlertas moduloAlertas = new ModuloAlertas(30.0, 80.0);
        ModuloRegistroHistorico moduloHistorico = new ModuloRegistroHistorico();

        sensorCentro.registrarObservador(painelPrincipal);
        sensorCentro.registrarObservador(moduloAlertas);
        sensorCentro.registrarObservador(moduloHistorico);

        sensorZonaIndustrial.registrarObservador(painelPrincipal);
        sensorZonaIndustrial.registrarObservador(moduloAlertas);
        sensorZonaIndustrial.registrarObservador(moduloHistorico);

        System.out.println("=== Nova leitura sensor Centro ===");
        sensorCentro.atualizarLeitura(28.5, 55.0, 60.0);

        System.out.println("=== Nova leitura sensor Zona Industrial ===");
        sensorZonaIndustrial.atualizarLeitura(33.2, 45.0, 92.0);

        System.out.println("=== Outra leitura sensor Centro ===");
        sensorCentro.atualizarLeitura(31.0, 65.0, 70.0);
    }
}
