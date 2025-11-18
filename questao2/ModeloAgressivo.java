public class ModeloAgressivo implements PerfilRiscoStrategy {

    @Override
    public double calcularRisco(Cliente cliente) {
        double base = 50.0;
        base += cliente.getToleranciaRisco() * 3.0;
        base += cliente.getRendaMensal() / 10000.0 * 10.0;
        base -= cliente.getIdade() * 0.3;
        base += cliente.getExperienciaInvestimentos() * 1.5;

        if (base < 0) base = 0;
        if (base > 100) base = 100;
        return base;
    }

    @Override
    public String getNomeModelo() {
        return "Modelo Agressivo";
    }
}
