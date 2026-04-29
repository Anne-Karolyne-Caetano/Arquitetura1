# AulaConsumer

Projeto de aula demonstrando o consumo de mensagens com **RabbitMQ** em Java, utilizando o protocolo AMQP.

## O que faz

Conecta-se a um broker RabbitMQ local e fica escutando a fila `send-email`. Ao receber uma mensagem, imprime o conteúdo no console.

## Tecnologias

- Java
- Gradle
- RabbitMQ (`amqp-client 5.20.0`)
- SLF4J (logging)

## Pré-requisitos

- JDK 11+
- RabbitMQ rodando em `localhost` com usuário/senha padrão (`guest/guest`)

## Como executar

```bash
./gradlew run
```

Ou execute a classe `Main` diretamente pela IDE.

## Estrutura

```
src/main/java/br/edu/ifal/
├── Main.java        # Ponto de entrada: configura conexão e inicia o consumer
└── MyConsumer.java  # Implementação do consumer que processa as mensagens
```
