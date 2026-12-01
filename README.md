# Configuracao--Padrao-Singleton

Atividade de Padrões de Projeto em **Java 17** aplicando o **Padrão Singleton** para gerenciar o arquivo de configuração de um jogo (`resources/config.ini`).

## Arquitetura e Decisões de Projeto

- **Singleton (Lazy Initialization + Double-Checked Locking):** A classe `GameConfig` restringe o construtor como `private` e mantém uma única instância em memória (`private static volatile GameConfig instance`). O arquivo `config.ini` é lido do disco apenas na primeira chamada a `GameConfig.getInstance()`.
- **Encapsulamento (Somente Leitura):** Os 15 campos são `private` e expostos apenas via *getters* tipados (`int`, `boolean`, `String`), evitando mutações acidentais do estado global compartilhado.
- **Leitura e Parsing Seguro (`java.nio.file`):** Utiliza `Files.readAllLines` em UTF-8 e `split("=", 2)` para preservar caracteres `=` em valores Base64 (`WindowInfo`, `LVWindowInfo`) e aceitar valores vazios (`WorkingDirectory=`).

## Estrutura do Projeto

- `resources/config.ini` — Arquivo de configuração do jogo.
- `src/GameConfig.java` — Modelo da configuração e implementação do Singleton.
- `src/Main.java` — Demonstração da leitura única, impressão dos dados, acesso via getters e validação de referência em memória.

## Como Compilar e Executar (Java 17)

```bash
javac -d bin src/*.java
java -cp bin Main
```