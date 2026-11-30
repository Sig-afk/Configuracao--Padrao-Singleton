import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class GameConfig {
    private static final Path CONFIG_PATH = Path.of("resources", "config.ini");

    private static volatile GameConfig instance;

    // Contador para comprovar que o arquivo é lido apenas uma vez
    private static int diskReadCount = 0;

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
    private String workingDirectory = "";

    private GameConfig() {
        // Executa o I/O de disco apenas uma vez na criação da instância única
        loadConfig(CONFIG_PATH);
    }

    // Getters e Setters
    public int getAppId() {
        return appId;
    }

    public int getBuildId() {
        return buildId;
    }

    public String getUserName() {
        return userName;
    }

    public String getLanguage() {
        return language;
    }

    public String getDlcName() {
        return dlcName;
    }

    public String getSignature() {
        return signature;
    }

    public boolean isOffline() {
        return offline;
    }

    public boolean isAutoDLC() {
        return autoDLC;
    }

    public boolean isUpdateDB() {
        return updateDB;
    }

    public boolean isWaitForExit() {
        return waitForExit;
    }

    public boolean isNoOperation() {
        return noOperation;
    }

    public String getWindowInfo() {
        return windowInfo;
    }

    public String getLvWindowInfo() {
        return lvWindowInfo;
    }

    public String getApplicationPath() {
        return applicationPath;
    }

    public String getWorkingDirectory() {
        return workingDirectory;
    }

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

    public static int getDiskReadCount() {
        return diskReadCount;
    }

    private void loadConfig(Path path) {
        if (Files.notExists(path)) {
            throw new IllegalStateException(
                    "Arquivo de configuração não encontrado em: " + path.toAbsolutePath());
        }

        diskReadCount++;
        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            parseLines(lines);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível carregar o arquivo de configuração: " + path, e);
        }
    }

    private void parseLines(List<String> lines) {
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#") || trimmed.startsWith(";")) {
                continue;
            }

            // O limite 2 garante quebra apenas no primeiro '=', preservando padding Base64
            // (= / ==)
            // e aceitando chaves com valor vazio (ex.: WorkingDirectory=)
            String[] parts = trimmed.split("=", 2);
            if (parts.length < 2) {
                continue;
            }

            String key = parts[0].trim();
            if (key.isEmpty()) {
                continue;
            }
            String value = parts[1].trim();
            assignProperty(key, value);
        }
    }

    private void assignProperty(String key, String value) {
        switch (key) {
            case "AppId" -> this.appId = parseInt(key, value);
            case "BuildId" -> this.buildId = parseInt(key, value);
            case "UserName" -> this.userName = value;
            case "Language" -> this.language = value;
            case "DLCName" -> this.dlcName = value;
            case "Signature" -> this.signature = value;
            case "Offline" -> this.offline = parseFlag(key, value);
            case "AutoDLC" -> this.autoDLC = parseFlag(key, value);
            case "UpdateDB" -> this.updateDB = parseFlag(key, value);
            case "WaitForExit" -> this.waitForExit = parseFlag(key, value);
            case "NoOperation" -> this.noOperation = parseFlag(key, value);
            case "WindowInfo" -> this.windowInfo = value;
            case "LVWindowInfo" -> this.lvWindowInfo = value;
            case "ApplicationPath" -> this.applicationPath = value;
            case "WorkingDirectory" -> this.workingDirectory = value;
            default -> {
            }
        }
    }

    private int parseInt(String key, String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor inteiro inválido para '" + key + "': " + value, e);
        }
    }

    // Necessário porque Boolean.parseBoolean("1") retorna false em Java
    private boolean parseFlag(String key, String value) {
        return switch (value) {
            case "1" -> true;
            case "0" -> false;
            default -> throw new IllegalArgumentException(
                    "Valor booleano esperado (0 ou 1) para '" + key + "', recebido: " + value);
        };
    }

    @Override
    public String toString() {
        // Text Block (Java 15+/17) mantém a formatação legível sem concatenações manuais
        return """
                === Configurações do Jogo ===
                AppId            : %d
                UserName         : %s
                Language         : %s
                Offline          : %s
                AutoDLC          : %s
                BuildId          : %d
                DLCName          : %s
                UpdateDB         : %s
                Signature        : %s
                WindowInfo       : %s
                LVWindowInfo     : %s
                ApplicationPath  : %s
                WorkingDirectory : %s
                WaitForExit      : %s
                NoOperation      : %s
                """.formatted(
                appId,
                userName,
                language,
                offline,
                autoDLC,
                buildId,
                dlcName,
                updateDB,
                signature,
                windowInfo,
                lvWindowInfo,
                applicationPath,
                workingDirectory,
                waitForExit,
                noOperation);
    }
}
