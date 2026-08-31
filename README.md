# Projeto Lampada 💡

Este projeto foi criado para praticar conceitos básicos de **Programação Orientada a Objetos (POO)** em Java.  
A ideia é simular o comportamento de uma lâmpada, com atributos e métodos que representam suas ações.

---

## 🚀 Funcionalidades
- Criar uma lâmpada com **cor** e **potência**.
- Ligar e desligar a lâmpada.
- Verificar o **status** (ligada ou desligada).
- Simular a ação de **iluminar**.
- Separar saídas com uma linha (`linha()`).

---

## 📂 Estrutura do Projeto
- `luz.java` → Classe que define os atributos e métodos da lâmpada.
- `Lampada.java` → Classe principal com o método `main`, usada para testar o funcionamento.

---

## 🛠️ Tecnologias
- Linguagem: **Java**
- Paradigma: **POO (Programação Orientada a Objetos)**

---

## 📖 Exemplo de Uso
```java
luz c1 = new luz("Amarela", 40);
luz c2 = new luz("Branca", 60);

c1.ligar();
c1.status();
c1.iluminar();

c2.status();
c2.iluminar();
mpada

