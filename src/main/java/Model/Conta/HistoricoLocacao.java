package Model.Conta;

public class HistoricoLocacao {
    private Locacao locacao;
    
    //construct
    public HistoricoLocacao(Locacao locacao) {
        this.locacao = locacao;
    }
    
    public Locacao getLocacao() {
        return locacao;
    }
}