package Model.Conta;

import Model.Cliente.Cliente;
import Model.Filme.Filme;

import java.util.ArrayList;
import java.util.Date;

//atributos
public class Conta {
    private Cliente cliente;
    private int numeroConta;
    private double saldoDevedor;
    private ArrayList<HistoricoLocacao> locacao;

//construct
    public Conta(Cliente cliente, int numero, double saldoDevedor, ArrayList<HistoricoLocacao> locacao) {
        this.cliente = cliente;
        this.numeroConta = numero;
        this.saldoDevedor = saldoDevedor;  
        this.locacao = new ArrayList<>();
    }

//getters e setters
    public Cliente getCliente() {
        return cliente;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldoDevedor() {
        return saldoDevedor;
    }

    public void setSaldoDevedor(double saldoDevedor) {
        this.saldoDevedor = saldoDevedor;
    }

    public ArrayList<HistoricoLocacao> getLocacao() {
        return locacao;
    }

//locarFilmes - MÉTODO CORRIGIDO
public void locarFilmes(Filme[] filmes) {
    Locacao novaLocacao = new Locacao(new Date());
    for (Filme filme : filmes) {
        if (filme != null) {
            novaLocacao.addFilme(filme);
        }
    }
    // IMPORTANTE: Adicionar a locação ao histórico
    HistoricoLocacao novoHistorico = new HistoricoLocacao(novaLocacao);
    this.locacao.add(novoHistorico);
    
    // Atualizar o saldo devedor
    this.saldoDevedor += novaLocacao.getValorTotalAPagar();
}

//extratoHistorico - MÉTODO CORRIGIDO
public String extratoHistorico() {
    StringBuilder extrato = new StringBuilder();
    extrato.append(".:: Histórico de Locações de: ").append(cliente.getNome()).append(" ::.\n\n");

    if (locacao.isEmpty()) {
        extrato.append("Nenhuma locação realizada.\n");
    } else {
        int contador = 1;
        for (HistoricoLocacao historicoLocacao : locacao) {
            Locacao loc = historicoLocacao.getLocacao();
            extrato.append("Locação ").append(contador).append(":\n");
            extrato.append("Data: ").append(loc.getData()).append("\n");
            extrato.append("Filmes locados (").append(loc.getQuantidadeFilmes()).append("):\n");
            
            for (Filme filme : loc.getFilmes()) {
                extrato.append("- ").append(filme.getTitulo())
                      .append(" (").append(filme.getAno())
                      .append(") - R$ ").append(String.format("%.2f", filme.getValorLocacao())).append("\n");
            }
            
            extrato.append("Valor Total da Locação: R$ ").append(String.format("%.2f", loc.getValorTotalAPagar())).append("\n");
            extrato.append("-".repeat(40)).append("\n");
            contador++;
        }
        
        extrato.append("TOTAL GERAL: R$ ").append(String.format("%.2f", this.saldoDevedor));
    }

    return extrato.toString();
}

//pagarDebito
    public void pagarDebito(double valor){
        if (valor > 0) {
            this.saldoDevedor -= valor;
            if (this.saldoDevedor < 0) {
                this.saldoDevedor = 0.0;
            }
        }
    }
}