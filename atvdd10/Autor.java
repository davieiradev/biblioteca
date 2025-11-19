package atvdd10;

public class Autor {
    private String nome;
    private String nacionalidade;
    private String dtNasc;
    
    public Autor(String nome, String nacionalidade, String dtNasc) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.dtNasc = dtNasc;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getDtNasc() {
        return dtNasc;
    }

    public void setDtNasc(String dtNasc) {
        this.dtNasc = dtNasc;
    }

    public void ExibirInformacoes(){
        System.out.println(nome);
        System.out.println(dtNasc);
        System.out.println(nacionalidade);
    }
}
