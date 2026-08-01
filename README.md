# Controle de Estoque em Java 📦

Uma aplicação de interface de linha de comando (CLI) desenvolvida em Java para simular a gestão de um pequeno estoque de produtos.

## 🚀 Funcionalidades

* **Cadastro de Produtos:** Permite adicionar novos itens e suas respectivas quantidades iniciais ao sistema.
* **Atualização de Estoque:** Sistema de busca por nome para localizar um produto específico e atualizar o volume armazenado.
* **Relatório de Inventário:** Exibição completa de todos os itens cadastrados, incluindo:
  * Posição e quantidade de cada produto.
  * Cálculo do total geral de itens armazenados.
  * Identificação automática dos produtos com o **maior** e o **menor** volume em estoque.
* **Validação de Entrada:** Tratamento de opções do menu para evitar que o usuário digite comandos inválidos.

## 🛠️ Tecnologias Utilizadas

* **Java:** Linguagem principal (utilizando a classe `Scanner` para entrada de dados e `Arrays` nativos para armazenamento em memória).

## 🎮 Como Executar

1. Certifique-se de ter o [JDK (Java Development Kit)](https://www.oracle.com/java/technologies/downloads/) instalado na sua máquina.
2. Clone este repositório ou faça o download do arquivo `Estoque.java`.
3. Abra o terminal e navegue até a pasta onde o arquivo está salvo.
4. Compile o código com o comando:
   ```bash
   javac Estoque.java
