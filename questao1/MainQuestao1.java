//PADRAO UTILIZADO : Factory Method

public class MainQuestao1 {

    public static void main(String[] args) {
        RelatorioFactory fabricaDiaria = new RelatorioDiarioFactory();
        RelatorioFactory fabricaSemanal = new RelatorioSemanalFactory();

        fabricaDiaria.gerarRelatorio();
        fabricaSemanal.gerarRelatorio();
    }
}
