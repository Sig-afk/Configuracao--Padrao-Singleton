public class Main {

    public static void main(String[] args) {
        // Primeira solicitação: lê o arquivo do disco e carrega a instância em memória
        GameConfig config = GameConfig.getInstance();

        // Imprime todos os dados armazenados na instância
        System.out.println(config);

        // Exemplo de acesso individual por outros módulos do jogo
        System.out.println("=== Acesso Individual ===");
        System.out.println("Jogo (AppId): " + config.getAppId());
        System.out.println("Jogador     : " + config.getUserName());
        System.out.println("Idioma      : " + config.getLanguage());
        System.out.println("DLC         : " + config.getDlcName());
        System.out.println("Modo Offline: " + config.isOffline());
    }
}