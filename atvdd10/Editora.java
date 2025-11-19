package atvdd10;

public class Editora {
    private int cod;
    private String nome;
    private String pais;
    private int ano;

    
    public Editora(int cod, String nome, String pais, int ano) {
        this.cod = cod;
        this.nome = nome;
        this.pais = pais;
        this.ano = ano;
    }
    public int getCod() {
        return cod;
    }
    public void setCod(int cod) {
        this.cod = cod;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }

    public void ExibirInformacoes(){
        System.out.println(nome);
        System.out.println(pais);
        System.out.println(cod);
        System.out.println(ano);
    }
}
