# Sistema de Gerenciamento de Contas Bancárias

Projeto desenvolvido em Java para praticar Programação Orientada a Objetos (POO), manipulação de coleções e tratamento de exceções personalizadas.

## Objetivo

Desenvolver um sistema simples para gerenciar contas bancárias, permitindo cadastrar contas, consultar saldos, realizar depósitos e saques, aplicando regras básicas de validação.

## Funcionalidades

- Cadastro de contas bancárias.
- Busca de contas pelo número.
- Consulta de saldo.
- Realização de depósitos.
- Realização de saques.
- Validação de operações bancárias.
- Tratamento de exceções personalizadas.

## Tecnologias e conceitos

- Java
- Programação Orientada a Objetos (POO)
- Encapsulamento
- HashMap
- Métodos e construtores
- Tratamento de exceções
- Exceções personalizadas

## Estrutura do projeto

```text
src/
├── Main.java
├── ContaBancaria.java
├── GerenciadorDeContas.java
├── ContaNaoEncontradaException.java
└── SaldoInsuficienteException.java
```

## Regras de negócio

- Não é permitido cadastrar duas contas com a mesma chave.
- Não é permitido realizar depósitos com valores iguais ou inferiores a zero.
- Não é permitido realizar saques com valores iguais ou inferiores a zero.
- Saques não podem ultrapassar o saldo disponível.
- Operações em contas inexistentes geram uma exceção específica.

## Como executar

1. Clone o repositório.
2. Abra o projeto em uma IDE compatível com Java.
3. Execute a classe `Main.java`.

## Objetivo de aprendizagem

Este projeto tem como finalidade consolidar conhecimentos fundamentais de Java, especialmente a organização de classes, encapsulamento, coleções e tratamento de exceções em aplicações orientadas a objetos.