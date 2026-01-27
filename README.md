# Projeto Java Kafka - E-Commerce

Sistema de exemplo em Java usando **Apache Kafka** para processamento de eventos de e-commerce com produção e consumo de mensagens.

## 📋 Descrição

Este projeto demonstra a implementação de um sistema de eventos baseado em Kafka com as seguintes funcionalidades:

- **Produtor** (`NewOrderMain`): Envia mensagens de novos pedidos para o tópico `ECOMMERCE_NEW_ORDER`
- **Consumidor** (`FraudDetectorService`): Processa mensagens e simula detecção de fraude
- **Estrutura modular**: Serviços independentes para diferentes responsabilidades (email, fraude, logs)

## 🛠️ Pré-requisitos

- **Java 21** ou superior
- **Maven 3.8+** instalado
- **Apache Kafka** em execução e acessível
  - Endereço padrão: `172.29.118.28:9092` (IP do eth0 do WSL)
  - Ajuste conforme seu ambiente (ex: `localhost:9092`)

## 📂 Estrutura do Projeto

```
projeto-java-kafka/
├── common-kafka/          # Módulo compartilhado com utilitários Kafka
├── service-email/         # Serviço de envio de emails
├── service-fraud/         # Serviço de detecção de fraude
├── service-log/           # Serviço de logging
├── service-new-order/     # Serviço de novos pedidos
├── pom.xml               # POM pai do projeto
└── README.md             # Este arquivo
```

## 💡 Tópicos Kafka

| Tópico | Descrição | Produtor | Consumidor |
|--------|-----------|----------|------------|
| `ECOMMERCE_NEW_ORDER` | Mensagens de novos pedidos | `NewOrderMain` | `FraudDetectorService` |

## 🏗️ Build

### Compilar o projeto

```bash
mvn clean package -DskipTests
```

### (Opcional) Copiar dependências

Útil para executar via `java` diretamente:

```bash
mvn dependency:copy-dependencies -DoutputDirectory=target/dependency
```

## 🚀 Execução

### Pré-requisitos de execução

Antes de executar qualquer serviço, certifique-se de que:
1. O Kafka está rodando e acessível
2. Os tópicos foram criados (veja seção abaixo)
3. Ajuste os endereços dos brokers conforme necessário

### Criar tópicos no Kafka

```bash
# Defina o caminho para os binários do Kafka
export KAFKA_BIN=~/kafka/bin

# Crie o tópico de novos pedidos
${KAFKA_BIN}/kafka-topics.sh --create \
  --topic ECOMMERCE_NEW_ORDER \
  --bootstrap-server 172.29.118.28:9092 \
  --replication-factor 1 \
  --partitions 3
```

### Executar o Produtor (NewOrderMain)

#### Via Maven

```bash
mvn exec:java -Dexec.mainClass="ecommerce.NewOrderMain"
```

#### Via Java direto

```bash
# Windows
java -cp target/classes;target/dependency/* ecommerce.NewOrderMain

# Linux / macOS
java -cp target/classes:target/dependency/* ecommerce.NewOrderMain
```

### Executar o Consumidor (FraudDetectorService)

#### Via Maven

```bash
mvn exec:java -Dexec.mainClass="ecommerce.FraudDetectorService"
```

#### Via Java direto

```bash
# Windows
java -cp target/classes;target/dependency/* ecommerce.FraudDetectorService

# Linux / macOS
java -cp target/classes:target/dependency/* ecommerce.FraudDetectorService
```

## ⚙️ Configuração

### Alterar endereço do broker Kafka

O endereço padrão do broker está configurado em:
- `src/main/java/ecommerce/NewOrderMain.java`
- Valor atual: `172.29.118.28:9092`

Alternativas comuns:
- Desenvolvimento local: `localhost:9092`
- Docker: `kafka:9092` (em rede Docker)

## 📝 Detalhes dos Serviços

- **NewOrderMain**: Envia uma mensagem de exemplo com o valor `"123,123,40028922"` (userId, orderId, amount)
- **FraudDetectorService**: Consome do tópico `ECOMMERCE_NEW_ORDER` e processa cada registro, imprimindo informações e simulando checagem de fraude

## 🤝 Contribuição

Este é um projeto de exemplo. Contribuições são bem-vindas! Sinta-se à vontade para:
- Abrir issues com sugestões ou bugs
- Enviar pull requests com melhorias
- Documentar novos serviços ou funcionalidades

## 📄 Licença

Este projeto é fornecido como exemplo educacional.
