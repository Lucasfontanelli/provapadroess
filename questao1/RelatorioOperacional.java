public interface RelatorioOperacional {

    void prepararDados();
    void gerarConteudo();
    void formatar();

    default void executar() {
        prepararDados();
        gerarConteudo();
        formatar();
    }

    String getNome();
}
