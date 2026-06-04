# Sistema de Cadastro de Funcionários
UC Dual — Algoritmos e Programação | Oracle Academy × ANIMA 2026

---

## Sobre o projeto

Sistema desenvolvido em Java para cadastro de funcionários e cálculo automático de salário conforme o tipo de vínculo. O salário base é fixo para todos os colaboradores, com acréscimos que variam de acordo com a categoria.

---

## Como executar

**Pré-requisito:** ter o [JDK](https://www.oracle.com/java/technologies/downloads/) instalado.

```bash
# 1. Compilar
javac SistemaColaboradores.java

# 2. Executar
java SistemaColaboradores
```

> ⚠️ No comando `java`, não use `.\` nem `.class` — apenas o nome da classe.

---

## Funcionalidades

| Opção | Descrição |
|-------|-----------|
| 1 | Cadastrar Funcionário Padrão |
| 2 | Cadastrar Funcionário Comissionado |
| 3 | Cadastrar Funcionário de Produção |
| 0 | Sair e exibir lista de cadastrados |

---

## Regras de cálculo de salário

**Salário base:** R$ 2.000,00 (constante para todos)

| Tipo | Dados extras | Cálculo |
|------|-------------|---------|
| Padrão | — | `R$ 2.000,00` |
| Comissionado | Valor das vendas + % comissão | `2000 + (vendas × comissão / 100)` |
| Produção | Qtd de peças + valor por peça | `2000 + (qtd × valor da peça)` |

---

## Conceitos aplicados

- `final` — constante do salário base (`SALARIO_BASE`)
- `ArrayList` — armazenamento dinâmico dos funcionários
- `Scanner` — leitura de dados pelo teclado
- `do-while` — loop do menu principal
- `switch` — seleção das opções do menu
- `for` — percorre a lista na exibição final

---

## Exemplo de uso

```
===== MENU =====
1 - Cadastrar Funcionario Padrao
2 - Cadastrar Funcionario Comissionado
3 - Cadastrar Funcionario de Producao
0 - Sair
Opcao: 1

Nome: Flavio
Matricula: 123
Funcionario cadastrado! Salario: R$ 2000,00

Opcao: 2

Nome: Maria
Matricula: 234
Informe valor das vendas: 8000
Informe comissao percentual: 5
Funcionario cadastrado! Salario: R$ 2400,00

Opcao: 3

Nome: Paulo
Matricula: 456
Informe qtde de pecas: 150
Informe valor da peca: 0,20
Funcionario cadastrado! Salario: R$ 2030,00

Opcao: 0
Encerrando...

===== FUNCIONARIOS CADASTRADOS =====
1. Nome: Flavio  | Matricula: 123 | Tipo: Padrao        | Salario: R$ 2000,00
2. Nome: Maria   | Matricula: 234 | Tipo: Comissionado  | Salario: R$ 2400,00
3. Nome: Paulo   | Matricula: 456 | Tipo: Producao      | Salario: R$ 2030,00
```

---

## Estrutura do projeto

```
A3/
├── SistemaColaboradores.java   # código-fonte
└── SistemaColaboradores.class  # gerado após compilação
```
