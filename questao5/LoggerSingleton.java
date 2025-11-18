import java.time.LocalDateTime;

public class LoggerSingleton {

    private static volatile LoggerSingleton instance;

    private final String nomeArquivoLog;

    private LoggerSingleton(String nomeArquivoLog) {
        this.nomeArquivoLog = nomeArquivoLog;
        System.out.println("Inicializando LoggerSingleton com arquivo: " + nomeArquivoLog);
    }

    public static LoggerSingleton getInstance() {
        if (instance == null) {
            synchronized (LoggerSingleton.class) {
                if (instance == null) {
                    instance = new LoggerSingleton("aplicacao.log");
                }
            }
        }
        return instance;
    }

    public void log(LogLevel level, String mensagem) {
        String linha = String.format("[%s] [%s] %s",
                LocalDateTime.now(), level.name(), mensagem);
        escreverEmArquivo(linha);
        enviarParaServidor(linha);
    }

    private synchronized void escreverEmArquivo(String linha) {
        System.out.println("(Arquivo " + nomeArquivoLog + ") " + linha);
    }

    private void enviarParaServidor(String linha) {
        System.out.println("(Servidor de monitoramento) " + linha);
    }
}
