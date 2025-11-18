public interface SensorAmbiental {

    void registrarObservador(ObservadorSensor observador);
    void removerObservador(ObservadorSensor observador);
    void notificarObservadores();
}
