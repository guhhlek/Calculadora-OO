# 🧮 Projeto Calculadora em Java

Este projeto implementa uma calculadora simples utilizando conceitos de Programação Orientada a Objetos (POO) em Java, com interface gráfica (GUI) em Swing e testes unitários com JUnit 5.

---

## 🧱 Estrutura

- `Calculadora.java`: Classe que implementa as operações básicas (soma, subtração, multiplicação e divisão).
- `CalculadoraApp.java`: Interface gráfica em Swing, permitindo interação do usuário com a calculadora.
- `CalculadoraTest.java`: Testes unitários para todas as operações, incluindo casos de divisão por zero.

---

## 🔧 Funcionalidades

### Classe `Calculadora`

- Interface limpa e intuitiva com cores suaves.
- Campos de entrada para os dois números.
- Botões para as quatro operações básicas (+, -, ×, ÷).
- Campo de resultado destacado.
- Validação de entrada para impedir números inválidos ou divisão por zero.

### Classe `CalculadoraTest`

- Testa todas as operações da Calculadora.
- Inclui testes de casos especiais, como divisão por zero.

---

## ▶️ Como executar

### 1. Pré-requisitos

Java instalado no seu sistema. Você pode verificar com:
```
java -version
```

### 2. Compilar o projeto

Na pasta do projeto, execute:

```
javac src/Calculadora.java src/CalculadoraApp.java
```

### 3. Rodar a calculadora
```
java -cp src CalculadoraApp
```

### 4. Rodar os testes (JUnit 5)

Certifique-se de ter o JUnit 5 no classpath (por exemplo, na pasta lib):
```
javac -cp "lib/junit-platform-console-standalone-1.9.4.jar;src" src/CalculadoraTest.java
java -jar lib/junit-platform-console-standalone-1.9.4.jar -cp src --scan-classpath
```