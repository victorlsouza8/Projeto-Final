package controller;

import model.ItemVenda;
import model.Produto;
import model.Venda;
import service.Caixa;

import java.util.ArrayList;

public class VendaController {
    private ArrayList<Produto> bancoDadosProdutos;
    private Venda vendaAtual;
    private Caixa caixa;
    private ArrayList<Venda> historicoVendas; // Nível 4: Histórico

    public VendaController() {
        this.caixa = new Caixa();
        this.historicoVendas = new ArrayList<>();
        this.bancoDadosProdutos = new ArrayList<>();
        inicializarProdutosExemplo();
        novaVenda();
    }

    private void inicializarProdutosExemplo() {
        bancoDadosProdutos.add(new Produto(1, "Refrigerante", 6.00, 50));
        bancoDadosProdutos.add(new Produto(2, "Chocolate", 4.50, 30));
        bancoDadosProdutos.add(new Produto(3, "Agua Mineral", 3.00, 100));
    }

    public void novaVenda() {
        this.vendaAtual = new Venda();
    }

    public Produto buscarProdutoPorCodigo(int codigo) {
        for (Produto p : bancoDadosProdutos) {
            if (p.getCodigo() == codigo) return p;
        }
        return null;
    }

    public Produto buscarProdutoPorNome(String nome) {
        for (Produto p : bancoDadosProdutos) {
            if (p.getNome().equalsIgnoreCase(nome)) return p;
        }
        return null;
    }

    public String adicionarItemAVenda(int codigo, int quantidade) {
        Produto p = buscarProdutoPorCodigo(codigo);
        if (p == null) return "Produto não encontrado!";
        if (p.getEstoque() < quantidade) return "Estoque insuficiente! Disponível: " + p.getEstoque();

        ItemVenda item = new ItemVenda(p, quantidade);
        vendaAtual.adicionarItem(item);
        return "Sucesso";
    }

    public void aplicarDesconto(double percentual) {
        vendaAtual.setDescontoPercentual(percentual);
    }

    public double finalizarVenda(double valorPago) {
        double total = vendaAtual.calcularTotal();
        double troco = caixa.calcularTroco(valorPago, total);

        // Baixar Estoque
        for (ItemVenda item : vendaAtual.getItens()) {
            item.getProduto().baixarEstoque(item.getQuantidade());
        }

        // Registrar venda no histórico
        historicoVendas.add(vendaAtual);
        return troco;
    }

    public Venda getVendaAtual() { return vendaAtual; }
    public ArrayList<Produto> getTodosProdutos() { return bancoDadosProdutos; }
}