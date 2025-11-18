public class Cliente {

    private String nome;
    private int idade;
    private double rendaMensal;
    private double patrimonioTotal;
    private int toleranciaRisco;
    private int experienciaInvestimentos;

    public Cliente(String nome, int idade, double rendaMensal, double patrimonioTotal,
                   int toleranciaRisco, int experienciaInvestimentos) {
        this.nome = nome;
        this.idade = idade;
        this.rendaMensal = rendaMensal;
        this.patrimonioTotal = patrimonioTotal;
        this.toleranciaRisco = toleranciaRisco;
        this.experienciaInvestimentos = experienciaInvestimentos;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public double getPatrimonioTotal() {
        return patrimonioTotal;
    }

    public int getToleranciaRisco() {
        return toleranciaRisco;
    }

    public int getExperienciaInvestimentos() {
        return experienciaInvestimentos;
    }
}
