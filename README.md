# Sistema de Gerenciamento de Biblioteca Digital

Este projeto foi desenvolvido como uma atividade prática durante meus estudos de **Java Back-end**.

A proposta foi criar um programa simples para simular o funcionamento de uma biblioteca, permitindo cadastrar livros e usuários, realizar empréstimos e devoluções e guardar os dados para que não sejam perdidos ao fechar o programa.

O desenvolvimento também foi uma oportunidade para praticar alguns recursos da linguagem Java e entender melhor como organizar as responsabilidades entre classes.

## Funcionalidades

- Cadastro e listagem de livros.
- Cadastro e listagem de usuários.
- Empréstimo de livros.
- Devolução de livros.
- Verificação de disponibilidade dos livros.
- Tratamento de exceção personalizada quando um livro já está emprestado.
- Salvamento e carregamento dos dados usando serialização em arquivos.

## Tecnologias e conceitos praticados

- Java
- Programação Orientada a Objetos (POO)
- Encapsulamento e relacionamento entre classes
- Exceções personalizadas (`try`, `catch` e `throw`)
- Serialização de objetos (`Serializable`)
- Ordenação com `Comparable` e `Comparator`
- Streams e Collectors
- Listas e manipulação de coleções

## Estrutura do projeto

```text
.
├── src/
│   ├── Main.java
│   ├── Biblioteca.java
│   ├── Livro.java
│   ├── Usuario.java
│   └── LivroIndisponivelException.java
├── .gitignore
└── README.md
```

## Como executar

É necessário ter o **JDK** instalado e configurado no computador.

1. Clone o repositório:

   ```bash
   git clone https://github.com/benniiijr/projeto-sistema-de-gerenciamento-de-biblioteca-digital.git
   ```

2. Entre na pasta do projeto:

   ```bash
   cd projeto-sistema-de-gerenciamento-de-biblioteca-digital
   ```

3. Compile os arquivos Java:

   **Windows (PowerShell):**

   ```powershell
   javac -encoding UTF-8 -d out src\*.java
   ```

4. Execute o programa:

   ```powershell
   java -cp out Main
   ```

## Persistência dos dados

O programa utiliza serialização de objetos para salvar as informações em dois arquivos:

- `livros.dat`: armazena os livros e seus dados.
- `usuarios.dat`: armazena os usuários cadastrados.

Esses arquivos são gerados durante a execução do programa e não precisam ser adicionados ao repositório.

## Sobre o desenvolvimento

Este é um projeto de estudo. Durante sua implementação, pratiquei a divisão do código em classes, a criação de métodos para cada operação e o uso de recursos do Java para tratar situações como empréstimos de livros indisponíveis.

Ainda estou em processo de aprendizado e pretendo continuar aprimorando meus conhecimentos por meio de projetos práticos.

---

Desenvolvido por **Benício** durante meus estudos de Back-end Java.
