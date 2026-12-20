import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcao = -1;

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.carregarLivros();
        biblioteca.carregarUsuarios();

        while (opcao != 0) {

            System.out.println("\n===== BIBLIOTECA DIGITAL =====");
            System.out.println("1 - Cadastrar livro e usuário");
            System.out.println("2 - Realizar empréstimo");
            System.out.println("3 - Devolver livro");
            System.out.println("4 - Listar livros");
            System.out.println("5 - Listar usuários");
            System.out.println("6 - Listar livros por ano");
            System.out.println("7 - Buscar livros por autor");
            System.out.println("8 - Buscar usuário por email");
            System.out.println("9 - Agrupar livros por autor");
            System.out.println("10 - Buscar livro por título");
            System.out.println("11 - Ordenar livros por ano usando Stream");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1: {
                    System.out.print("\nDigite o nome do livro: ");
                    String tituloLivro = sc.nextLine();

                    System.out.print("\nDigite o nome do autor: ");
                    String autorLivro = sc.nextLine();

                    System.out.print("\nDigite o ano publicado: ");
                    int anoPublicadoLivro = sc.nextInt();
                    sc.nextLine();

                    System.out.print("\nDigite o nome do usuário: ");
                    String nomeUsuario = sc.nextLine();

                    System.out.print("\nDigite o email do usuário: ");
                    String emailUsuario = sc.nextLine();

                    Livro livro = new Livro(
                            tituloLivro,
                            autorLivro,
                            anoPublicadoLivro,
                            false
                    );

                    Usuario usuario = new Usuario(nomeUsuario, emailUsuario);

                    biblioteca.cadastrarLivro(livro);
                    biblioteca.cadastrarUsuario(usuario);

                    System.out.println("Cadastro realizado com sucesso!");
                    break;
                }

                case 2: {
                    System.out.print("\nDigite o título do livro: ");
                    String tituloLivro = sc.nextLine();

                    System.out.print("\nDigite o email do usuário: ");
                    String emailUsuario = sc.nextLine();

                    Usuario usuarioEncontrado = null;

                    for (Usuario usuario : biblioteca.getUsuarios()) {
                        if (usuario.getEmailUsuario().equalsIgnoreCase(emailUsuario)) {
                            usuarioEncontrado = usuario;
                            break;
                        }
                    }

                    if (usuarioEncontrado != null) {
                        try {
                            boolean emprestimoRealizado =
                                    biblioteca.emprestarLivro(tituloLivro, usuarioEncontrado);

                            if (emprestimoRealizado) {
                                System.out.println("Empréstimo realizado com sucesso!");
                            } else {
                                System.out.println("Livro não encontrado!");
                            }

                        } catch (LivroIndisponivelException erro) {
                            System.out.println(erro.getMessage());
                        }
                    } else {
                        System.out.println("Usuário não encontrado!");
                    }

                    break;
                }

                case 3: {
                    System.out.print("Digite o título do livro que deseja devolver: ");
                    String tituloLivro = sc.nextLine();

                    biblioteca.devolverLivro(tituloLivro);
                    break;
                }

                case 4: {
                    System.out.println("\n===== LIVROS CADASTRADOS =====");

                    biblioteca.getLivros().sort(null);

                    for (Livro livro : biblioteca.getLivros()) {
                        System.out.println("Título: " + livro.getTituloLivro());
                        System.out.println("Autor: " + livro.getAutorLivro());
                        System.out.println("Ano: " + livro.getAnoPublicadoLivro());

                        if (livro.isEmprestadoLivro()) {
                            System.out.println("Disponibilidade: Emprestado");
                        } else {
                            System.out.println("Disponibilidade: Disponível");
                        }

                        System.out.println("----------------------------");
                    }

                    break;
                }

                case 5: {
                    System.out.println("\n===== USUÁRIOS CADASTRADOS =====");

                    for (Usuario usuario : biblioteca.getUsuarios()) {
                        System.out.println("Nome: " + usuario.getNomeUsuario());
                        System.out.println("Email: " + usuario.getEmailUsuario());
                        System.out.println("----------------------------");
                    }

                    break;
                }

                case 6: {
                    System.out.println("\n===== LIVROS POR ANO =====");

                    biblioteca.getLivros().sort(
                            (livro1, livro2) ->
                                    Integer.compare(
                                            livro1.getAnoPublicadoLivro(),
                                            livro2.getAnoPublicadoLivro()
                                    )
                    );

                    for (Livro livro : biblioteca.getLivros()) {
                        System.out.println(
                                livro.getTituloLivro() + " - " +
                                        livro.getAnoPublicadoLivro()
                        );
                    }

                    break;
                }

                case 7: {
                    System.out.print("Digite o nome do autor: ");
                    String autorLivro = sc.nextLine();

                    biblioteca.getLivros().stream()
                            .filter(livro -> livro.getAutorLivro()
                                    .equalsIgnoreCase(autorLivro))
                            .forEach(livro -> System.out.println(
                                    "Título: " + livro.getTituloLivro() +
                                            " | Ano: " + livro.getAnoPublicadoLivro()
                            ));

                    break;
                }

                case 8: {
                    System.out.print("Digite o email do usuário: ");
                    String emailUsuario = sc.nextLine();

                    biblioteca.getUsuarios().stream()
                            .filter(usuario -> usuario.getEmailUsuario()
                                    .equalsIgnoreCase(emailUsuario))
                            .map(Usuario::getNomeUsuario)
                            .findFirst()
                            .ifPresentOrElse(
                                    nome -> System.out.println("Usuário encontrado: " + nome),
                                    () -> System.out.println("Usuário não encontrado!")
                            );

                    break;
                }

                case 9: {
                    System.out.println("\n===== LIVROS AGRUPADOS POR AUTOR =====");

                    biblioteca.getLivros().stream()
                            .collect(Collectors.groupingBy(Livro::getAutorLivro))
                            .forEach((autor, livros) -> {
                                System.out.println("\nAutor: " + autor);

                                livros.forEach(livro ->
                                        System.out.println("- " + livro.getTituloLivro())
                                );
                            });

                    break;
                }

                case 10: {
                    System.out.print("Digite o título do livro: ");
                    String tituloLivro = sc.nextLine();

                    biblioteca.getLivros().stream()
                            .filter(livro -> livro.getTituloLivro()
                                    .equalsIgnoreCase(tituloLivro))
                            .findFirst()
                            .ifPresentOrElse(
                                    livro -> System.out.println(
                                            "Livro encontrado: " + livro.getTituloLivro() +
                                                    " | Autor: " + livro.getAutorLivro() +
                                                    " | Ano: " + livro.getAnoPublicadoLivro()
                                    ),
                                    () -> System.out.println("Livro não encontrado!")
                            );

                    break;
                }

                case 11: {
                    System.out.println("\n===== LIVROS ORDENADOS POR ANO =====");

                    biblioteca.getLivros().stream()
                            .sorted((livro1, livro2) ->
                                    Integer.compare(
                                            livro1.getAnoPublicadoLivro(),
                                            livro2.getAnoPublicadoLivro()
                                    ))
                            .forEach(livro ->
                                    System.out.println(
                                            "Título: " + livro.getTituloLivro() +
                                                    " | Ano: " + livro.getAnoPublicadoLivro()
                                    )
                            );

                    break;
                }

                case 0:
                    System.out.println("Encerrando biblioteca...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        biblioteca.salvarLivros();
        biblioteca.salvarUsuarios();

        sc.close();
    }
}