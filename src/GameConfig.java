public class GameConfig {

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
}