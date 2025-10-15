package Principal;

import Model.Conta.Conta;
import Model.Cliente.Cliente;
import Model.Filme.Filme;
import Model.Conta.Locacao;
import Model.Conta.HistoricoLocacao;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //filmes com valores variados
        Filme filme1 = new Filme("O Poderoso Chefão", 1972, "Drama", 6.50);
        Filme filme2 = new Filme("Vingadores: Ultimato", 2019, "Ação", 8.00);
        Filme filme3 = new Filme("Titanic", 1997, "Romance", 5.50);
        Filme filme4 = new Filme("Matrix", 1999, "Ficção Científica", 7.00);
        Filme filme5 = new Filme("Cidade de Deus", 2002, "Drama", 5.00);
        Filme filme6 = new Filme("O Senhor dos Anéis", 2001, "Fantasia", 7.50);
        Filme filme7 = new Filme("Pulp Fiction", 1994, "Crime", 6.00);
        Filme filme8 = new Filme("Coringa", 2019, "Drama", 6.50);
        Filme filme9 = new Filme("Parasita", 2019, "Thriller", 5.50);
        Filme filme10 = new Filme("Interestelar", 2014, "Ficção Científica", 7.50);
        Filme filme11 = new Filme("A Origem", 2010, "Ficção Científica", 6.50);
        Filme filme12 = new Filme("Gladiador", 2000, "Ação", 5.50);

        //clientes
        Cliente danilo = new Cliente("Danilo Farias", "777.555.222-00", "Rua do Mobral", "81 99999-9999");
        Cliente joao = new Cliente("João Basante", "132.456.789-00", "Rua Sou Lindo", "81 99999-9999");
        Cliente maria = new Cliente("Maria Costa", "123.456.789-00", "Rua da Costa", "81 99999-9999");

        //contas
        Conta contaDanilo = new Conta(danilo, 1001, 0.0, new ArrayList<>());
        Conta contaJoao = new Conta(joao, 1002, 0.0, new ArrayList<>());
        Conta contaMaria = new Conta(maria, 1003, 0.0, new ArrayList<>());

        System.out.println("=== SISTEMA DE LOCADORA DE FILMES ===\n");
        System.out.println("Iniciando locações para os clientes...\n");

        // LOCAÇÕES PARA DANILO (5 locações)
        System.out.println("Processando locações para " + danilo.getNome());
        contaDanilo.locarFilmes(new Filme[]{filme1, filme2}); // R$ 14.50
        contaDanilo.locarFilmes(new Filme[]{filme3, filme4, filme5}); // R$ 17.50
        contaDanilo.locarFilmes(new Filme[]{filme6}); // R$ 7.50
        contaDanilo.locarFilmes(new Filme[]{filme7, filme8, filme9}); // R$ 18.00
        contaDanilo.locarFilmes(new Filme[]{filme10, filme11, filme12}); // R$ 19.50

        // LOCAÇÕES PARA JOÃO (4 locações)  
        System.out.println("Processando locações para " + joao.getNome());
        contaJoao.locarFilmes(new Filme[]{filme2, filme6}); // R$ 15.50
        contaJoao.locarFilmes(new Filme[]{filme1, filme7, filme10}); // R$ 20.00
        contaJoao.locarFilmes(new Filme[]{filme4, filme8}); // R$ 13.50
        contaJoao.locarFilmes(new Filme[]{filme3, filme9, filme11, filme12}); // R$ 23.50

        // LOCAÇÕES PARA MARIA (4 locações)
        System.out.println("Processando locações para " + maria.getNome());
        contaMaria.locarFilmes(new Filme[]{filme5, filme6, filme7}); // R$ 18.50
        contaMaria.locarFilmes(new Filme[]{filme1}); // R$ 6.50
        contaMaria.locarFilmes(new Filme[]{filme2, filme8, filme9, filme10}); // R$ 27.50
        contaMaria.locarFilmes(new Filme[]{filme3, filme4}); // R$ 12.50

        System.out.println("\n" + "=".repeat(50));
        System.out.println("EXTRATOS DE LOCAÇÃO DOS CLIENTES");
        System.out.println("=".repeat(50) + "\n");

        // IMPRIMINDO OS EXTRATOS
        System.out.println(contaDanilo.extratoHistorico());
        System.out.println("\n" + "=".repeat(50) + "\n");

        System.out.println(contaJoao.extratoHistorico());
        System.out.println("\n" + "=".repeat(50) + "\n");

        System.out.println(contaMaria.extratoHistorico());
        System.out.println("\n" + "=".repeat(50) + "\n");

        System.out.println("RESUMO DO SISTEMA");
        System.out.println("=".repeat(50));
        System.out.println("Total de clientes: 3");
        System.out.println("Total de filmes disponíveis: 12");
        
        // Calculando totais de locações
        int totalLocacoes = contaDanilo.getLocacao().size() + contaJoao.getLocacao().size() + contaMaria.getLocacao().size();
        double totalArrecadado = contaDanilo.getSaldoDevedor() + contaJoao.getSaldoDevedor() + contaMaria.getSaldoDevedor();
        
        System.out.println("Total de locações realizadas: " + totalLocacoes);
        System.out.println("Total arrecadado: R$ " + String.format("%.2f", totalArrecadado));
        System.out.println("Sistema executado com sucesso!");
        System.out.println("=".repeat(50));
    }
}