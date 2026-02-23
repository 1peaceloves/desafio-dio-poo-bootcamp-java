# Desafio DIO - Programação Orientada a Objetos

## 📝 Descrição
Projeto desenvolvido para o desafio da Digital Innovation One (DIO) aplicando os 4 pilares da Programação Orientada a Objetos em Java.

## 🎯 Pilares da POO Aplicados

### 1️⃣ Abstração
- Classe abstrata `Conteudo` que representa a abstração de um conteúdo educacional
- Define estrutura comum para cursos e mentorias

### 2️⃣ Encapsulamento
- Todos os atributos são privados
- Acesso controlado através de getters e setters
- Implementação interna protegida

### 3️⃣ Herança
- `Curso` e `Mentoria` herdam de `Conteudo`
- Reutilização de código e comportamento
- Hierarquia de classes bem definida

### 4️⃣ Polimorfismo
- Método `calcularXp()` sobrescrito nas classes filhas
- Cada tipo de conteúdo calcula XP de forma diferente
- Referência genérica através da classe `Conteudo`

## 🏗️ Estrutura do Projeto

```
src/
├── Main.java
└── br/com/dio/desafio/dominio/
    ├── Conteudo.java (Classe Abstrata)
    ├── Curso.java
    ├── Mentoria.java
    ├── Dev.java
    └── Bootcamp.java
```

## 🚀 Como Executar

1. Certifique-se de ter o JDK 11 ou superior instalado
2. Compile o projeto:
```bash
javac -d bin src/Main.java src/br/com/dio/desafio/dominio/*.java
```
3. Execute:
```bash
java -cp bin Main
```

## 💡 Funcionalidades

- Criação de cursos com carga horária
- Criação de mentorias com data
- Criação de bootcamps com múltiplos conteúdos
- Inscrição de devs em bootcamps
- Progressão nos conteúdos
- Cálculo de XP acumulado

## 👨‍💻 Exemplo de Uso

O projeto demonstra:
- 2 desenvolvedores se inscrevendo no mesmo bootcamp
- Progressão em conteúdos
- Cálculo de XP diferenciado por tipo de conteúdo
- Gerenciamento de conteúdos inscritos vs concluídos

---
**Desenvolvido para o desafio DIO - Aprenda na Prática POO** 💛🧡
