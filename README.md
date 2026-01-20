Projeto Java Kafka - Exemplo

Descrição
- Projeto de exemplo em Java usando Apache Kafka.
- Contém um produtor (`NewOrderMain`) que envia mensagens para o tópico `ECOMMERCE_NEW_ORDER` e um consumidor (`FraudDetectorService`) que processa essas mensagens e simula checagem de fraude.

Pré-requisitos
- Java 21 instalado
- Maven instalado
- Um broker Kafka em execução acessível (o código usa `172.29.118.28:9092` por padrão - ip do eth0 do meu WSL)

Tópicos
- `ECOMMERCE_NEW_ORDER`: mensagens de novos pedidos (produzidas por `NewOrderMain` e consumidas por `FraudDetectorService`).

Build
1. Empacote a aplicação:

```bash
mvn -DskipTests package
```

2. (Opcional — útil para executar via `java`) Copie as dependências:

```bash
mvn dependency:copy-dependencies -DoutputDirectory=target/dependency
```

Executando

Observação: os comandos abaixo pressupõem que o Kafka esteja disponível no endereço configurado em `NewOrderMain.url`. Altere esse valor se necessário.

- Executar o produtor (`NewOrderMain`):

```bash
mvn exec:java -Dexec.mainClass="ecommerce.NewOrderMain"
```

ou (após copiar dependências):

```bash
Windows:
java -cp target/classes;target/dependency/* ecommerce.NewOrderMain

Linux / macOS:
java -cp target/classes:target/dependency/* ecommerce.NewOrderMain
```

- Executar o consumidor (`FraudDetectorService`):

```bash
mvn exec:java -Dexec.mainClass="ecommerce.FraudDetectorService"
```

ou (após copiar dependências):

```bash
Windows:
java -cp target/classes;target/dependency/* ecommerce.FraudDetectorService

Linux / macOS:
java -cp target/classes:target/dependency/* ecommerce.FraudDetectorService
```

Criar o tópico no Kafka (exemplo):

```bash
# caminho para binários do Kafka
KAFKA_BIN=~/kafka/bin

${KAFKA_BIN}/kafka-topics.sh --create --topic ECOMMERCE_NEW_ORDER --bootstrap-server 172.29.118.28:9092 --replication-factor 1 --partitions 3
```

Notas
- O `url` do broker está definido em `src/main/java/ecommerce/NewOrderMain.java` como `172.29.118.28:9092`. Ajuste conforme seu ambiente (por exemplo `localhost:9092`).
- `NewOrderMain` envia uma mensagem de exemplo com valor `"123,123,40028922"`.
- `FraudDetectorService` consome do tópico e imprime informações de cada registro, simulando processamento.

Contribuição
- Este é um exemplo simples. Sinta-se à vontade para abrir issues ou enviar PRs com melhorias.
