# 💱 Conversor de Moedas em Java

Conversor de moedas em **Java com POO**, para converter real em moeda estrangeira e moeda estrangeira em real, com precisão para valores em dinheiro e terminal colorido estilo Wall Street.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Status](https://img.shields.io/badge/status-concluído-green?style=for-the-badge)

> **Status:** v1 concluída. O `Main` está pronto, com menu, loop e terminal colorido.

![Terminal colorido do conversor](screenshot-terminal.jpg)

---

## 📌 Sobre o projeto

O **conversorMoeda** é uma aplicação de terminal em **Java** que converte valores entre real e outras moedas, nos dois sentidos.

Moedas disponíveis:

| Moeda | Símbolo |
|-------|---------|
| Dólar | $ |
| Euro | € |
| Libra Esterlina | £ |
| Iene | ¥ |
| Real | R$ |

---

## 🧱 Como funciona: POO na prática

A classe mãe é a `Moeda`. Cada moeda herda dela com `extends` e chama o construtor da mãe com `super`.

- `Moeda.java`: guarda `nome`, `símbolo` e `valorCotacao`, com getters
- `Dolar.java`, `Euro.java`, `Iene.java`, `LibraEsterlina.java` e `Real.java`: cada uma só chama `super` com seu nome, símbolo e cotação
- `Cores.java`: guarda os códigos ANSI das cores do terminal, com `RESET` para voltar à cor normal

### Conversão com `BigDecimal`

Valores em dinheiro usam `BigDecimal`, não `double`, para evitar erro de arredondamento.

- **De real para moeda:** divide o valor pela cotação, com 2 casas decimais e `RoundingMode.HALF_UP`
  ```java
  converterDeReal(valorEmReal)
  ```
- **De moeda para real:** multiplica o valor pela cotação, com 2 casas decimais e `RoundingMode.HALF_UP`
  ```java
  converterParaReal(valorEmMoeda)
  ```

A leitura aceita ponto e vírgula: o valor digitado é lido como texto e a vírgula é trocada por ponto antes de virar `BigDecimal`.

---

## 🧭 Menu

O menu do `Main` tem 8 opções e repete até a opção `0 - Sair`:

| Opção | Conversão |
|:-----:|-----------|
| `1` | Real para Dólar |
| `2` | Real para Euro |
| `3` | Real para Libra |
| `4` | Real para Iene |
| `5` | Dólar para Real |
| `6` | Euro para Real |
| `7` | Libra para Real |
| `8` | Iene para Real |
| `0` | Sair |

### 🎨 Cores do terminal

| Elemento | Cor |
|----------|-----|
| Título | Amarelo dourado |
| Dólar | Verde |
| Euro | Azul |
| Libra | Roxo |
| Iene | Vermelho |
| Sair | Branco |

Cada resultado aparece na cor da sua moeda.

---

## 📁 Estrutura do repositório

```text
conversorMoeda/
├── README.md
├── pom.xml
├── screenshot-terminal.jpg
├── src/
│   └── main/
│       └── java/
│           └── Conversor/
│               ├── Main.java
│               ├── Moeda.java
│               ├── Dolar.java
│               ├── Euro.java
│               ├── Iene.java
│               ├── LibraEsterlina.java
│               ├── Real.java
│               └── Cores.java
└── .gitignore
```

---

## 🛠️ Tecnologias

- **Linguagem:** Java (versão configurada no `pom.xml`)
- **Build:** Maven
- **Entrada e saída:** `java.util.Scanner` e `System.out`
- **Precisão monetária:** `java.math.BigDecimal` com `RoundingMode.HALF_UP`
- **Controle de fluxo:** `while (true)` com `switch/case` e `return` para sair
- **Terminal colorido:** códigos ANSI na classe `Cores`
- **IDE:** IntelliJ IDEA

---

## 💻 Como executar

### Pelo IntelliJ

1. Clone o repositório
2. Abra o projeto no IntelliJ IDEA
3. Abra `src/main/java/Conversor/Main.java`
4. Clique no botão verde ▶ ao lado do `main`

### Pelo terminal

```bash
# compilar com o Maven
mvn compile

# executar a classe Main
java -cp target/classes Conversor.Main
```

Exemplo de teste: opção `1`, cotação `5.40` e valor `270` dão US$ `50,00`. Opção `5`, cotação `5.40` e valor `50` dão R$ `270,00`.

---

## 🚀 O que foi feito

- [x] Classe mãe `Moeda` com `BigDecimal`
- [x] Subclasses `Dolar`, `Euro`, `Iene`, `LibraEsterlina` e `Real`
- [x] `Main` com menu antes da leitura da opção, com loop `while (true)`
- [x] Leitura da cotação e do valor, chamando `converterDeReal` ou `converterParaReal`
- [x] Terminal colorido com a classe `Cores`
- [x] Leitura aceitando ponto e vírgula

---

## 👩‍💻 Autora

**Yasmin Moreno Mendes**

Trainee em Java na Foursys (Fourcamp) · Estudante de Engenharia de Software na UNISA · Foco em back-end, Java e FinTechs

[![GitHub](https://img.shields.io/badge/GitHub-yayamin2-181717?style=flat-square&logo=github)](https://github.com/yayamin2)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-yasminmorenomendes-0077B5?style=flat-square&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/yasminmorenomendes)
