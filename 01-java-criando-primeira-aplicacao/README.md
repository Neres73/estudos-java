# 01 — Java: criando a sua primeira aplicação

Desafio final do curso: um **simulador de conta bancária** no terminal.

## O que faz
- Mostra os dados do cliente (nome, tipo de conta e saldo)
- Menu em laço: **1** depositar · **2** sacar · **3** ver saldo · **4** sair
- Validações: não aceita depósito ou saque com valor zero ou negativo, e não deixa sacar mais que o saldo

## Conceitos praticados
Variáveis e tipos (`String`, `double`, `int`), leitura do teclado com `Scanner`, `while` e `break`, `if / else if / else`

## Como rodar
```bash
javac Main.java
java Main
```

## Próximos passos
- Tratar entrada inválida (letra no lugar de número)
- Usar `switch` no menu e formatar o saldo com `printf`
- No próximo curso (Orientação a Objetos): levar as regras para uma classe `Conta`
