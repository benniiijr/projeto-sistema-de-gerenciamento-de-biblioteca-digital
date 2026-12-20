import java.io.Serializable;

public class Livro implements Serializable, Comparable<Livro> {

    private String tituloLivro;
    private String autorLivro;
    private int anoPublicadoLivro;
    private boolean emprestadoLivro;
    private Usuario usuarioEmprestimo;

    public Livro(String tituloLivro, String autorLivro, int anoPublicadoLivro, boolean emprestadoLivro) {
        this.tituloLivro = tituloLivro;
        this.autorLivro = autorLivro;
        this.anoPublicadoLivro = anoPublicadoLivro;
        this.emprestadoLivro = emprestadoLivro;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public String getAutorLivro() {
        return autorLivro;
    }

    public int getAnoPublicadoLivro() {
        return anoPublicadoLivro;
    }

    public boolean isEmprestadoLivro() {
        return emprestadoLivro;
    }

    public Usuario getUsuarioEmprestimo() {
        return usuarioEmprestimo;
    }

    @Override
    public int compareTo(Livro outroLivro) {
        return this.tituloLivro.compareToIgnoreCase(outroLivro.tituloLivro);
    }

    public void emprestarLivro(Usuario usuario) throws LivroIndisponivelException {

        if (emprestadoLivro) {
            throw new LivroIndisponivelException("Livro já está emprestado!");
        }

        this.emprestadoLivro = true;
        this.usuarioEmprestimo = usuario;
    }

    public void devolverLivro() {
        this.emprestadoLivro = false;
        this.usuarioEmprestimo = null;
    }
}