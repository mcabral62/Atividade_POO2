# Atividade POO 2 - CRUD Java com JDBC 🚀

Este projeto foi desenvolvido para a disciplina de **Programação Orientada a Objetos 2**. Ele consiste em uma aplicação Java que realiza operações de CRUD (Create, Read, Update, Delete) em um banco de dados utilizando a API JDBC.

## 📋 Funcionalidades

O sistema está dividido em classes modulares para facilitar a manutenção e o entendimento:

- **Conexão:** Gerenciamento centralizado da conexão com o banco (`DatabaseConnection.java`).
- **Setup:** Criação automatizada do Banco de Dados e das Tabelas.
- **Operações:**
  - Inserção de registros.
  - Leitura/Consulta de dados.
  - Deleção de registros.
- **Testes:** Script rápido para validar se o banco está alcançável.

## 🛠️ Tecnologias Utilizadas

* **Java JDK 17+**
* **MySQL / SQL Server** (Executando via Docker)
* **Driver JDBC:** `mysql-connector-j-9.7.0.jar`
* **VS Code** com extensões Java e SQL Server

## 📂 Estrutura do Projeto

```text
Atividade_POO2/
├── src/
│   ├── App.java                 # Ponto de entrada da aplicação
│   ├── DatabaseConnection.java  # Configuração da URL, Usuário e Senha
│   ├── CriarBancoDeDados.java   # Script de criação do Schema
│   ├── CriarTabelas.java        # Estrutura das tabelas
│   ├── InserirRegistros.java    # Lógica de INSERT
│   ├── LerRegistros.java        # Lógica de SELECT
│   └── DeletarRegistros.java    # Lógica de DELETE
├── lib/
│   └── mysql-connector-j-*.jar  # Driver de conexão
└── bin/                         # Arquivos compilados (.class)
