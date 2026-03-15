# 🍔 Sistema de Carrinho para Lanchonete

Projeto em **Java** que simula um carrinho de compras para uma lanchonete.  
Permite **adicionar itens**, **remover itens** e **calcular o total**.

## 🧩 Classes

### `Item`
- Representa um produto: nome, preço e código
- Exibe informações do item

### `Carrinho`
- Adiciona e remove itens
- Calcula preço total
- Imprime itens do carrinho

### `Main`
- Cria itens de exemplo
- Adiciona/remover itens
- Mostra resultado final

## 📂 Estrutura
```
src/
├─ dominio/
│ ├─ Carrinho.java
│ └─ Item.java
└─ Main.java
```
## ▶️ Exemplo de Saída
```
X-Burguer Foi adicionado no carrinho!
Coca-Cola 350ml Foi adicionado no carrinho!
Batata Frita Foi adicionado no carrinho!
Coca-Cola 350ml Foi removido do carrinho!
-------- Itens dentro do carrinho --------
Nome: X-Burger, Preço: 15.0, Código: 101
Nome: Batata Frita, Preço: 7.25, Código:103
Total a ser pago: R$22.25
```

## 👨‍💻 Autor

Desenvolvido como projeto de estudo em Java.

