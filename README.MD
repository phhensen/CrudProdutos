
# CRUD de Produtos - Empresa A

Cadastro de produtos com **Java**, **Swing** e **MySQL**, desenvolvido no curso Técnico em Desenvolvimento de Sistemas do SENAI.

O sistema cadastra, lista, altera e exclui produtos (Código, descrição, preço e estoque),
pelo Terminal (`MenuProdutos`) ou por uma janela (`TelaProdutos`).

## Tecnologias
- Java (JDK 25) e Visual Studio Code
- MySQL 9 e MySQL Workbench
-MySQL Connector/J 26.10.0 (pasta`lib`)

## Como Executar
1. No MySQL workbench, execute o script `banco_empresa_a.sql`.
2. Copie o arquivo `db.properties.exemplo`, renomeie a cópia `db.properties` e coloque a senha do seu MySQL.
3. Abra a pasta do projeto no VS Code
4. Execute `TesteConexao.java` para conferir a conexao e depois `TelaProduto.java` ou
`MenuProdutos.java`.

## Autor

Pedro Hensen Henrique - [https://github.com/phhensen] (https://github.com/phhensen/CrudProdutos)