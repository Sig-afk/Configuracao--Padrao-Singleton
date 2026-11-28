import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class GameConfig {
    private static final Path CONFIG_PATH = Path.of("resources", "config.ini");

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

    private GameConfig() {
        // Executa o I/O de disco apenas uma vez na criação da instância única
        loadConfig(CONFIG_PATH);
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

    private void loadConfig(Path path) {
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
            String value = parts[1].trim();
            assignProperty(key, value);
        }
    }

    private void assignProperty(String key, String value) {
    }
}
