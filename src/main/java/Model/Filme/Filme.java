package Model.Filme;

public class Filme {
    private String titulo;
    private int ano;
    private String genero;
    private double valorLocacao;

//construct
public Filme(String titulo, int ano, String genero, double valorLocacao) {
        this.titulo = titulo;
        this.ano = ano;
        this.genero = genero;
        this.valorLocacao = valorLocacao;
    }

//getters e setters
    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    public String getGenero() {
        return genero;
    }

    public double getValorLocacao() {
        return valorLocacao;
    }
}
