package Model.Conta;

import Model.Filme.Filme;

import java.util.ArrayList;
import java.util.Date;

//atributos
public class Locacao {
    private Date data;
    private double valorTotalAPagar;
    private ArrayList<Filme> filmes;

//construct 
    public Locacao(Date data) {
        this.data = new Date();
        this.valorTotalAPagar = 0.0;
        this.filmes = new ArrayList<>();
    }

//addFilme
    public void addFilme(Filme filme) {
        if (filme != null) {
            this.filmes.add(filme);
            this.valorTotalAPagar += filme.getValorLocacao();
        }
    }

//getters e setters
    public Date getData() {
        return data;
    }

    public double getValorTotalAPagar() {
        return valorTotalAPagar;
    }

    public ArrayList<Filme> getFilmes() {
        return filmes;
    }
    
    //contadorFilmes
    public int getQuantidadeFilmes() {
        return filmes.size();
    }
}