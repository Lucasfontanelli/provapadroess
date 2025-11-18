import java.util.ArrayList;
import java.util.List;

public class SensorAmbientalConcreto implements SensorAmbiental {

    private final String regiao;
    private final List<ObservadorSensor> observadores = new ArrayList<>();
    private DadosLeitura ultimaLeitura;

    public SensorAmbientalConcreto(String regiao) {
        this.regiao = regiao;
    }

    @Override
    public void registrarObservador(ObservadorSensor observador) {
        observadores.add(observador);
    }

    @Override
    public void removerObservador(ObservadorSensor observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        if (ultimaLeitura == null) {
            return;
        }
        for (ObservadorSensor o : observadores) {
            o.atualizar(ultimaLeitura);
        }
    }

    public void atualizarLeitura(double temperatura, double umidade, double indicePoluicao) {
        this.ultimaLeitura = new DadosLeitura(regiao, temperatura, umidade, indicePoluicao);
        notificarObservadores();
    }
}
