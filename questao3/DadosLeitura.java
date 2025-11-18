import java.time.LocalDateTime;

public class DadosLeitura {

    private final String regiao;
    private final double temperatura;
    private final double umidade;
    private final double indicePoluicao;
    private final LocalDateTime momentoLeitura;

    public DadosLeitura(String regiao, double temperatura, double umidade, double indicePoluicao) {
        this.regiao = regiao;
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.indicePoluicao = indicePoluicao;
        this.momentoLeitura = LocalDateTime.now();
    }

    public String getRegiao() {
        return regiao;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getUmidade() {
        return umidade;
    }

    public double getIndicePoluicao() {
        return indicePoluicao;
    }

    public LocalDateTime getMomentoLeitura() {
        return momentoLeitura;
    }
}
