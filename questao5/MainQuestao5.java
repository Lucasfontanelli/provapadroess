//PADRÃO UTILIZADO : Singleton

public class MainQuestao5 {

    public static void main(String[] args) {

        Runnable tarefa = () -> {
            LoggerSingleton logger = LoggerSingleton.getInstance();
            logger.log(LogLevel.INFO, "Log gerado pela thread " + Thread.currentThread().getName());
        };

        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(tarefa, "T" + i);
            t.start();
        }

        LoggerSingleton logger = LoggerSingleton.getInstance();
        logger.log(LogLevel.ERROR, "Erro de exemplo na thread principal.");
    }
}
