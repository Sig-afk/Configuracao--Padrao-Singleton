public final class GameConfig {

    // Instância única mantida em memória (volatile garante visibilidade entre
    // threads)
    private static volatile GameConfig instance;

    // Identificação e perfil do usuário
    private int appId;
    private int buildId;
    private String userName;
    private String language;
    private String dlcName;
    private String signature;

    // Flags de execução e atualização (mapeadas de 0/1 para boolean)
    private boolean offline;
    private boolean autoDLC;
    private boolean updateDB;
    private boolean waitForExit;
    private boolean noOperation;

    // Parâmetros de janela (Base64) e caminhos de execução
    private String windowInfo;
    private String lvWindowInfo;
    private String applicationPath;
    private String workingDirectory;

    // Construtor privado impede instanciação externa (ex.: new GameConfig())
    private GameConfig() {
        // A leitura do arquivo config.ini será conectada aqui na próxima etapa
    }

    /**
     * Retorna a instância única de GameConfig, criando-a apenas na primeira
     * chamada.
     */
    public static GameConfig getInstance() {
        // Double-Checked Locking: evita sincronização após a instância já estar
        // carregada
        if (instance == null) {
            synchronized (GameConfig.class) {
                if (instance == null) {
                    instance = new GameConfig();
                }
            }
        }
        return instance;
    }
}