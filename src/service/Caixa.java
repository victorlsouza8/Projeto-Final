package service;

public class Caixa {
    public double calcularTroco(double valorPago, double total) {
        if (valorPago < total) {
            return 0.0;
        }
        return valorPago - total;
    }
}