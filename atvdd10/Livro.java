package atvdd10;

public class Livro {
    private Autor autor;
    private Editora editora;
    private int Isbn;
    private String titulo;
    private int ano;

    public Livro(Autor autor, Editora editora, int Isbn, String titulo, int ano){
        this.autor = autor;
        this.editora = editora;
        this.Isbn = Isbn;
        this.titulo = titulo;
        this.ano = ano;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }

    public int getIsbn() {
        return Isbn;
    }

    public void setIsbn(int isbn) {
        Isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void ExibirInformacoes(){
        this.getAutor().ExibirInformacoes();
        this.getEditora().ExibirInformacoes();
        System.out.println(titulo);
        System.out.println(Isbn);
        System.out.println(ano);
    }
}
