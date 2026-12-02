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

## Prompt

Atue como um mentor de engenharia de software. Preciso resolver uma atividade sobre padrões de projeto aplicando o Padrão Singleton para gerenciar o arquivo de configuração de um jogo.

Requisitos da Atividade:
 Linguagem de programação: Java 17
 Modelagem: Criar uma classe que represente/modele o arquivo de configuração abaixo, permitindo que outros componentes do software acessem cada campo individualmente (ex: via métodos de acesso/getters ou propriedades).
 Padrão Singleton: Garantir que o arquivo de configuração seja lido apenas na primeira vez em que for solicitado, mantendo uma única instância carregada em memória para que chamadas subsequentes leiam os dados diretamente da memória.
 Saída: Ler o arquivo, armazená-lo na instância em memória e imprimir todos os dados carregados.

Arquivo de Configuração:

```ini
AppId=1649240
UserName=elamigos
Language=brazilian
Offline=0
AutoDLC=0
BuildId=10547147
DLCName=Returnal Pre-Purchase Entitlement
UpdateDB=1
Signature=FitGirl
WindowInfo=LAAAAAAAAAAIP50AAACIAAAATQMAAJACAAA=
LVWindowInfo=AwAAADEBAAByAAAApQAAAA==
ApplicationPath=../../../Returnal.exe
WorkingDirectory=
WaitForExit=1
NoOperation=0
```


Regras de Resposta e Fluxo de Trabalho (Obrigatório):

Não me entregue o código completo de uma vez. Guie-me através de um passo a passo incremental.
Um commit por etapa: Divida o desenvolvimento em etapas pequenas e lógicas. Cada etapa sugerida deve corresponder exatamente a um commit curto no meu repositório Git, agrupando apenas ajustes correlatos para que o histórico conte a história da construção da solução.
Execução Guiada: Nesta primeira resposta, apresente apenas a visão geral das etapas planejadas e os detalhes da Etapa 1 (com sua respectiva sugestão de commit).

