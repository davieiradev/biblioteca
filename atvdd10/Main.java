package atvdd10;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        List<Livro> livros = new ArrayList<>();

         while(true){
        int op = scan.nextInt();

        if (op == 0) {
            try {
            String nome = scan.next();
            String nacao = scan.next();
            String nasc = scan.next();
            Autor autor = new Autor(nome, nacao, nasc);
            
            int cod = scan.nextInt();
            String nome2 = scan.next();
            String pais = scan.next();
            int ano = scan.nextInt();
            Editora editora = new Editora(cod, nome2, pais, ano);

            int isbn = scan.nextInt();
            for (Livro l : livros) {
                if (isbn == l.getIsbn()) {
                    throw new isbnDup();
                }
            }
            String titulo = scan.next();
            int ano1 = scan.nextInt();
            Livro livro = new Livro(autor, editora, isbn, titulo, ano1);
            livros.add(livro);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        else if (op == 1) {

            try {
                if (livros.isEmpty()) {
                    throw new LivroNaoEnc();
                }
                int isbn = scan.nextInt();
            for (Livro l : livros) {
                if (isbn == l.getIsbn()) {
                    l.ExibirInformacoes();
                } 
            }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        else if (op == 2) {
             try {
                if (livros.isEmpty()) {
                    throw new LivroNaoEnc();
                }

                String nome = scan.next();
                List<Livro> encontrados = new ArrayList<>();
                   for (Livro l : livros) {
        if (l.getEditora().getNome().equalsIgnoreCase(nome)) {
            encontrados.add(l);
        }
    }

    if (encontrados.isEmpty()) {
        throw new EditoraNaoEnc();
    }

            for (Livro l : encontrados) {
                if (nome.equals(l.getEditora().getNome())) {
                    l.getEditora().ExibirInformacoes();
                } 
            }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        else if (op == 3) {
            try {
                if (livros.isEmpty()) {
                    throw new LivroNaoEnc();
                }


                 String nome = scan.next();
                List<Livro> encontrados = new ArrayList<>();
                   for (Livro l : livros) {
        if (l.getAutor().getNome().equalsIgnoreCase(nome)) {
            encontrados.add(l);
        }
    }

    if (encontrados.isEmpty()) {
        throw new AutorNaoEnc();
    }
            for (Livro l : encontrados) {
                if (nome.equals(l.getAutor().getNome())) {
                    l.getAutor().ExibirInformacoes();
                } 
            }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        else if (op == 4) {
            break;
        }
        
    }
    }
   
}
