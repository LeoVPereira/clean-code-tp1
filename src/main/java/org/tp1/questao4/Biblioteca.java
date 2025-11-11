package org.tp1.questao4;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class Biblioteca {
    private final List<Livro> livros;

    public Biblioteca() {
        this.livros = new ArrayList<>();
    }

    public void adicionarLivro(String titulo) {
        livros.add(new Livro(titulo));
    }

    public boolean emprestarLivro(String titulo) {
        Optional<Livro> livro = buscarLivro(titulo);
        if (livro.isPresent() && livro.get().isDisponivel()) {
            livro.get().emprestar();
            return true;
        }
        return false;
    }

    public boolean devolverLivro(String titulo) {
        Optional<Livro> livro = buscarLivro(titulo);
        if (livro.isPresent()) {
            livro.get().devolver();
            return true;
        }
        return false;
    }

    private Optional<Livro> buscarLivro(String titulo) {
        return livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    public List<Livro> listarLivros() {
        return new ArrayList<>(livros);
    }
}
