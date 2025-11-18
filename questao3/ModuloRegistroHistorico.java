import java.util.ArrayList;
import java.util.List;

public class ModuloRegistroHistorico implements ObservadorSensor {

    private final List<DadosLeitura> historico = new ArrayList<>();

    @Override
    public void atualizar(DadosLeitura dados) {
        historico.add(dados);
        System.out.println("[ModuloRegistroHistorico] Registrando leitura para regiao "
                + dados.getRegiao() + " em " + dados.getMomentoLeitura());
        System.out.println("Total de registros armazenados: " + historico.size());
        System.out.println("--------------------------------");
    }

    public List<DadosLeitura> getHistorico() {
        return historico;
    }
}
