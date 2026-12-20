import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class Biblioteca {

    private List<Livro> livros;
    private List<Usuario> usuarios;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void cadastrarLivro(Livro livro) {
        this.livros.add(livro);
    }

    public boolean emprestarLivro(String titulo, Usuario usuario)
            throws LivroIndisponivelException {

        for (Livro livro : livros) {
            if (livro.getTituloLivro().equalsIgnoreCase(titulo)) {
                livro.emprestarLivro(usuario);
                return true;
            }
        }

        return false;
    }

    public void devolverLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTituloLivro().equalsIgnoreCase(titulo)) {
                if (livro.isEmprestadoLivro()) {
                    livro.devolverLivro();
                    System.out.println("Livro devolvido com sucesso!");
                } else {
                    System.out.println("Este livro não está emprestado!");
                }
                return;
            }
        }

        System.out.println("Livro não encontrado na biblioteca!");
    }

    public void cadastrarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    public void salvarLivros() {
        try (ObjectOutputStream salvarLivro = new ObjectOutputStream(
                new FileOutputStream("livros.dat"))) {

            salvarLivro.writeObject(livros);
            System.out.println("Livros salvos com sucesso!");

        } catch (IOException erro) {
            System.out.println("Erro ao salvar Livros! " + erro.getMessage());
        }
    }

    public void salvarUsuarios() {
        try (ObjectOutputStream salvarUsuarios = new ObjectOutputStream(
                new FileOutputStream("usuarios.dat"))) {

            salvarUsuarios.writeObject(usuarios);
            System.out.println("Usuarios salvos com sucesso!");

        } catch (IOException erro) {
            System.out.println("Erro ao salvar Usuarios! " + erro.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void carregarLivros() {
        try (ObjectInputStream carregarLivros = new ObjectInputStream(
                new FileInputStream("livros.dat"))) {

            this.livros = (List<Livro>) carregarLivros.readObject();
            System.out.println("Livros carregados com sucesso!");

        } catch (IOException erro) {
            System.out.println("Erro ao carregar Livros! " + erro.getMessage());

        } catch (ClassNotFoundException erro) {
            System.out.println("Classe não encontrada: " + erro.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void carregarUsuarios() {
        try (ObjectInputStream carregarUsuarios = new ObjectInputStream(
                new FileInputStream("usuarios.dat"))) {

            this.usuarios = (List<Usuario>) carregarUsuarios.readObject();
            System.out.println("Usuarios carregados com sucesso!");

        } catch (IOException erro) {
            System.out.println("Erro ao carregar Usuarios! " + erro.getMessage());

        } catch (ClassNotFoundException erro) {
            System.out.println("Classe não encontrada: " + erro.getMessage());
        }
    }
}