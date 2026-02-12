# 📚 CadastroPOO - Programação Back-end com Java

## 📌 Sobre o Projeto

Este projeto foi desenvolvido como Trabalho Prático da disciplina **DGT2821 - Programação Back-end com Java**.

O sistema consiste em um cadastro de clientes (Pessoa Física e Pessoa Jurídica), implementado em modo texto, utilizando os princípios da Programação Orientada a Objetos e persistência de dados em arquivos binários.

---

## 🎯 Objetivos do Projeto

- Aplicar herança e polimorfismo na definição de entidades
- Utilizar persistência de objetos em arquivos binários
- Implementar um sistema cadastral em modo texto
- Utilizar tratamento de exceções em Java
- Organizar o código utilizando classes de repositório

---

## 🛠️ Tecnologias Utilizadas

- Java
- JDK
- NetBeans (Projeto Ant - Java Application)
- Git e GitHub

---

## 🏗️ Estrutura do Projeto

CadastroPOO
├── src
│ ├── cadastropoo
│ │ └── CadastroPOO.java
│ └── model
│ ├── Pessoa.java
│ ├── PessoaFisica.java
│ ├── PessoaJuridica.java
│ ├── PessoaFisicaRepo.java
│ └── PessoaJuridicaRepo.java
└── nbproject


---

## 🧠 Conceitos Aplicados

### ✔ Herança
A classe `Pessoa` é a superclasse, sendo estendida por:
- `PessoaFisica`
- `PessoaJuridica`

### ✔ Polimorfismo
O método `exibir()` é sobrescrito nas classes filhas.

### ✔ Persistência
Utilização da interface `Serializable` para gravação e recuperação de objetos em arquivos binários.

### ✔ Tratamento de Exceções
Uso de `try/catch` nas operações de salvar e recuperar dados.

### ✔ Organização em Repositórios
Separação da lógica de armazenamento em classes específicas:
- `PessoaFisicaRepo`
- `PessoaJuridicaRepo`

---

## 💻 Funcionalidades do Sistema

O sistema permite:

1. Incluir Pessoa
2. Alterar Pessoa
3. Excluir Pessoa
4. Buscar pelo ID
5. Listar todos
6. Persistir dados em arquivo
7. Recuperar dados do arquivo
0. Encerrar programa

---

## 📂 Persistência de Dados

Os dados são armazenados nos arquivos:

[prefixo].fisica.bin
[prefixo].juridica.bin


---

## ▶ Como Executar

1. Abrir o projeto no NetBeans
2. Executar a classe principal `CadastroPOO`
3. Utilizar o menu em modo texto para interação

---

## 📖 Aprendizados

Este projeto reforçou na prática:

- Organização de código em camadas
- Separação de responsabilidades
- Uso de arquivos binários em Java
- Aplicação real de conceitos de POO

---

## 👩‍💻 Autora

Gleice Lordeiro  
Disciplina: DGT2821 - Programação Back-end com Java  
Curso: (coloque o nome do seu curso aqui)

