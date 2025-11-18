public class CalculadoraPerfilRisco {

    private PerfilRiscoStrategy estrategiaAtual;

    public CalculadoraPerfilRisco(PerfilRiscoStrategy estrategiaInicial) {
        this.estrategiaAtual = estrategiaInicial;
    }

    public void setEstrategia(PerfilRiscoStrategy novaEstrategia) {
        this.estrategiaAtual = novaEstrategia;
    }

    public void analisarCliente(Cliente cliente) {
        if (estrategiaAtual == null) {
            throw new IllegalStateException("Nenhum modelo de calculo definido.");
        }

        System.out.println("=== Analise de risco para cliente: " + cliente.getNome() + " ===");
        System.out.println("Modelo utilizado: " + estrategiaAtual.getNomeModelo());

        double score = estrategiaAtual.calcularRisco(cliente);

        System.out.println("Score de risco: " + score);

        String perfil;
        if (score < 30) {
            perfil = "Conservador";
        } else if (score < 70) {
            perfil = "Moderado";
        } else {
            perfil = "Agressivo";
        }

        System.out.println("Perfil sugerido: " + perfil);
        System.out.println();
    }
}
