public class ModeloConservador implements PerfilRiscoStrategy {

    @Override
    public double calcularRisco(Cliente cliente) {
        double score = 30.0;
        score += cliente.getToleranciaRisco() * 1.0;
        score += cliente.getPatrimonioTotal() / 100000.0 * 2.0;
        score -= cliente.getIdade() * 0.6;
        score += cliente.getExperienciaInvestimentos() * 0.5;

        if (score < 0) score = 0;
        if (score > 100) score = 100;
        return score;
    }

    @Override
    public String getNomeModelo() {
        return "Modelo Conservador";
    }
}
