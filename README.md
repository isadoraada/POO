# Desafio POO

Projeto desenvolvido para praticar os conceitos de **Programação Orientada a Objetos (POO)** em Java, simulando um sistema de gerenciamento de bootcamps, cursos e mentorias.

## Sobre o Projeto

Este projeto implementa um sistema onde desenvolvedores (Dev) podem se inscrever em bootcamps, que contêm diversos conteúdos (cursos e mentorias). À medida que os devs progridem nos conteúdos, eles acumulam XP (experiência).

## Conceitos de POO Aplicados

### 1. **Abstração**
- Classe abstrata `Conteudo` que define a estrutura base para cursos e mentorias
- Método abstrato `calcularXp()` implementado de formas diferentes em cada classe concreta

### 2. **Encapsulamento**
- Atributos privados em todas as classes
- Acesso controlado através de getters e setters
- Atributos `final` para datas do bootcamp (imutáveis após criação)

### 3. **Herança**
- `Curso` e `Mentoria` herdam de `Conteudo`
- Reaproveitamento de código (título, descrição, XP padrão)

### 4. **Polimorfismo**
- Objetos de tipo `Conteudo` podem referenciar instâncias de `Curso` ou `Mentoria`
- Método `calcularXp()` com comportamentos diferentes conforme a classe concreta

### 5. **Composição**
- `Bootcamp` contém coleções de `Dev` e `Conteudo`
- `Dev` contém coleções de conteúdos inscritos e concluídos

## Estrutura do Projeto

```
POO/
├── src/
│   ├── Main.java
│   └── desafio/
│       ├── Conteudo.java      # Classe abstrata base
│       ├── Curso.java          # Conteúdo com carga horária
│       ├── Mentoria.java       # Conteúdo com data
│       ├── Bootcamp.java       # Agrupa conteúdos e devs
│       └── Dev.java            # Desenvolvedor que participa
├── bin/                        # Arquivos compilados
└── lib/                        # Dependências
```

## Funcionalidades

- ✅ Criar cursos com carga horária específica
- ✅ Criar mentorias com datas agendadas
- ✅ Agrupar conteúdos em bootcamps
- ✅ Inscrever desenvolvedores em bootcamps
- ✅ Acompanhar progresso dos desenvolvedores
- ✅ Calcular XP acumulado pelos desenvolvedores

## 🛠️ Tecnologias

- Java 8+
- Collections Framework
- LocalDate API (java.time)