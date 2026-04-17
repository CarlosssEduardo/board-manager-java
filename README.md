# Board Manager - Java + MySQL

Projeto desenvolvido em Java 17 com JDBC e MySQL para simular o funcionamento de um board de tarefas no estilo kanban.

## Funcionalidades

- Criar board
- Criar board com colunas padrão
- Listar boards
- Buscar board por ID
- Alterar nome do board
- Deletar board
- Criar card
- Listar cards por coluna
- Mover card entre colunas
- Bloquear card com motivo
- Desbloquear card com motivo
- Registrar histórico de bloqueios
- Registrar histórico de movimentações
- Finalizar card
- Cancelar card
- Exibir board completo no console

## Tecnologias utilizadas

- Java 17
- JDBC
- MySQL
- IntelliJ IDEA
- Maven

## Estrutura do projeto

```text
src/main/java/br/com/carloseduardo
├── Main.java
├── connection
├── model
├── repository
└── service