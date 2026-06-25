package model;

import java.util.ArrayList;

public class Venda {
    private ArrayList<ItemVenda> itens;
    private double descontoPercentual;

    public Venda() {
        this.itens = new ArrayList<>();
        this.descontoPercentual = 0.0;
    }

    public void adicionarItem(ItemVenda item) {
        itens.add(item);
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (ItemVenda item : itens) {
            subtotal += item.getSubtotal();
        }
        return subtotal;
    }

    public double calcularDesconto() {
        return calcularSubtotal() * (descontoPercentual / 100.0);
    }

    public double calcularTotal() {
        return calcularSubtotal() - calcularDesconto();
    }

    public ArrayList<ItemVenda> getItens() { return itens; }
    public double getDescontoPercentual() { return descontoPercentual; }
    public void setDescontoPercentual(double descontoPercentual) { this.descontoPercentual = descontoPercentual; }
}