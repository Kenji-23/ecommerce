# Sistema de Comercio Eletronico em Java

Versao simples, feita como projeto iniciante de Programacao Orientada por Objetos.

## Ficheiros

- `SistemaEcommerce.java`: classe principal com o menu.
- `Produto.java`: classe do produto.
- `Usuario.java`: classe do usuario.
- `Carrinho.java`: classe do carrinho.
- `ItemCarrinho.java`: classe dos itens do carrinho.
- `Conexao.java`: liga o Java ao MySQL.
- `banco.sql`: cria a base de dados no phpMyAdmin.
- `Main.java`: classe principal que inicia o programa.

## Como criar a base de dados no phpMyAdmin

1. Abra o XAMPP ou WAMP.
2. Ligue o Apache e o MySQL.
3. Abra o phpMyAdmin.
4. Clique em `Importar`.
5. Escolha o ficheiro `banco.sql`.
6. Clique em `Executar`.

Isso cria a base de dados `ecommerce_poo` com as tabelas do sistema.

## Driver MySQL

Para Java conseguir ligar ao MySQL, coloque o ficheiro `mysql-connector-j.jar` nesta mesma pasta.

Pode descarregar o MySQL Connector/J no site oficial da MySQL.

## Como executar

No terminal, dentro desta pasta:

```bash
javac -cp ".;mysql-connector-j.jar" *.java
java -cp ".;mysql-connector-j.jar" Main
```

## Dados da conexao

No ficheiro `Conexao.java` esta configurado assim:

```java
private static final String URL = "jdbc:mysql://localhost:3306/ecommerce_poo";
private static final String USUARIO = "root";
private static final String SENHA = "";
```

Se o seu MySQL tiver senha, altere a variavel `SENHA`.

## Funcionalidades

- Cadastrar, listar, alterar e excluir produtos.
- Cadastrar, listar, alterar e excluir usuarios.
- Adicionar e remover produtos do carrinho.
- Finalizar compra.
- Criar pedidos na base de dados.
- Atualizar estoque.
- Relatorio de vendas.
- Relatorio de produtos mais vendidos.
- Relatorio de usuarios mais ativos.

## Conceitos de POO usados

- Classes e objetos.
- Atributos privados.
- Construtores.
- Metodos `get`.
- Encapsulamento.
- Composicao: carrinho tem varios itens.
- Uso de objetos dentro de outros objetos.
