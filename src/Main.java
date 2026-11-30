public class Main {

    public static void main(String[] args) {
        // Lê o arquivo do disco e carrega a instância em memória
        GameConfig config = GameConfig.getInstance();

        // Imprime todos os dados armazenados na instância
        System.out.println(config);

        // Exemplo de acesso individual
        System.out.println("=== Acesso Individual ===");
        System.out.println("Jogo (AppId): " + config.getAppId());
        System.out.println("Jogador     : " + config.getUserName());
        System.out.println("Idioma      : " + config.getLanguage());
        System.out.println("DLC         : " + config.getDlcName());
        System.out.println("Modo Offline: " + config.isOffline());

        // Segunda solicitação: deve retornar a mesma instância já em memória, sem reler o disco
        GameConfig secondRef = GameConfig.getInstance();

        System.out.println("\n=== Validação do Singleton ===");
        System.out.println("Mesma instância (==)? " + (config == secondRef));
        System.out.println("Hash instância 1    : " + System.identityHashCode(config));
        System.out.println("Hash instância 2    : " + System.identityHashCode(secondRef));
        System.out.println("Leituras de disco   : " + GameConfig.getDiskReadCount());
    }
}