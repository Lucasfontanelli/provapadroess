public class Transacao {

    private final String id;
    private final double valor;
    private final String paisOrigem;
    private final String paisDestino;
    private final String usuarioId;
    private final int scoreHistorico;
    private final String dispositivoId;
    private final boolean dispositivoReconhecido;

    public Transacao(String id,
                     double valor,
                     String paisOrigem,
                     String paisDestino,
                     String usuarioId,
                     int scoreHistorico,
                     String dispositivoId,
                     boolean dispositivoReconhecido) {

        this.id = id;
        this.valor = valor;
        this.paisOrigem = paisOrigem;
        this.paisDestino = paisDestino;
        this.usuarioId = usuarioId;
        this.scoreHistorico = scoreHistorico;
        this.dispositivoId = dispositivoId;
        this.dispositivoReconhecido = dispositivoReconhecido;
    }

    public String getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public String getPaisDestino() {
        return paisDestino;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public int getScoreHistorico() {
        return scoreHistorico;
    }

    public String getDispositivoId() {
        return dispositivoId;
    }

    public boolean isDispositivoReconhecido() {
        return dispositivoReconhecido;
    }
}
