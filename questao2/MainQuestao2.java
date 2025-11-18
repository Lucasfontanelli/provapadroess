//PADRAO UTILIZADO : Strategy

public class MainQuestao2 {

    public static void main(String[] args) {

        Cliente cliente1 = new Cliente(
                "Lucas",
                35,
                8000.0,
                150000.0,
                7,
                5
        );

        Cliente cliente2 = new Cliente(
                "Luiz",
                55,
                4000.0,
                500000.0,
                3,
                15
        );

        CalculadoraPerfilRisco calculadora = new CalculadoraPerfilRisco(new ModeloModerado());

        calculadora.analisarCliente(cliente1);
        calculadora.analisarCliente(cliente2);

        calculadora.setEstrategia(new ModeloAgressivo());
        calculadora.analisarCliente(cliente1);

        calculadora.setEstrategia(new ModeloConservador());
        calculadora.analisarCliente(cliente2);
    }
}
