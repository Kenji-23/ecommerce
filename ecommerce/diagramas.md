# Diagramas UML Simples

## Diagrama de Classes

```mermaid
classDiagram
    class SistemaEcommerce
    class Conexao
    class Produto
    class Usuario
    class Carrinho
    class ItemCarrinho

    SistemaEcommerce --> Conexao
    SistemaEcommerce --> Produto
    SistemaEcommerce --> Usuario
    SistemaEcommerce --> Carrinho
    Carrinho "1" *-- "*" ItemCarrinho
    ItemCarrinho "*" --> "1" Produto
```

## Casos de Uso

```mermaid
flowchart LR
    Utilizador((Utilizador))
    A[Gerir produtos]
    B[Gerir usuarios]
    C[Adicionar produtos ao carrinho]
    D[Finalizar compra]
    E[Ver relatorios]

    Utilizador --> A
    Utilizador --> B
    Utilizador --> C
    Utilizador --> D
    Utilizador --> E
```
