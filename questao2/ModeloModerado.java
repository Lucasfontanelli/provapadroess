public class ModeloModerado implements PerfilRiscoStrategy {

    @Override
    public double calcularRisco(Cliente cliente) {
        double score = 40.0;
        score += cliente.getToleranciaRisco() * 2.0;
        score += cliente.getPatrimonioTotal() / 100000.0 * 5.0;
        score -= cliente.getIdade() * 0.4;
        score += cliente.getExperienciaInvestimentos() * 1.0;

        if (score < 0) score = 0;
        if (score > 100) score = 100;
        return score;
    }

    @Override
    public String getNomeModelo() {
        return "Modelo Moderado";
    }
}
