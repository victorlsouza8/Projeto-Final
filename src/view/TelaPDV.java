package view;

import controller.VendaController;
import model.ItemVenda;
import model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaPDV extends JFrame {
    private VendaController controller;

    // Componentes Painel Produto
    private JTextField txtCodPesquisa, txtNomeProd, txtPrecoProd, txtEstoqueProd;
    private JButton btnPesquisar;

    // Componentes Painel Venda
    private JTextField txtCodVenda, txtQtdVenda;
    private JButton btnAdicionar;
    private JTable tabelaItens;
    private DefaultTableModel tableModel;

    // Componentes Painel Financeiro
    private JTextField txtSubtotal, txtDescontoPorc, txtTotal, txtValorPago, txtTroco;

    // Botões de ação principais
    private JButton btnNovaVenda, btnFinalizarVenda, btnCancelarVenda;

    public TelaPDV() {
        controller = new VendaController();
        setTitle("Sistema de Frente de Caixa / PDV");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- PAINEL SUPERIOR: CONSULTA DE PRODUTOS ---
        JPanel pnlProduto = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        pnlProduto.setBorder(BorderFactory.createTitledBorder("Painel do Produto (Consulta)"));

        pnlProduto.add(new JLabel("Cód/Nome:"));
        txtCodPesquisa = new JTextField(10);
        pnlProduto.add(txtCodPesquisa);

        btnPesquisar = new JButton("Pesquisar");
        pnlProduto.add(btnPesquisar);

        txtNomeProd = new JTextField(12); txtNomeProd.setEditable(false);
        txtPrecoProd = new JTextField(6); txtPrecoProd.setEditable(false);
        txtEstoqueProd = new JTextField(5); txtEstoqueProd.setEditable(false);

        pnlProduto.add(new JLabel("Nome:")); pnlProduto.add(txtNomeProd);
        pnlProduto.add(new JLabel("Preço R$:")); pnlProduto.add(txtPrecoProd);
        pnlProduto.add(new JLabel("Estoque:")); pnlProduto.add(txtEstoqueProd);

        add(pnlProduto, BorderLayout.NORTH);

        // --- PAINEL CENTRAL: CARRINHO DE COMPRAS ---
        JPanel pnlCentral = new JPanel(new BorderLayout(5, 5));
        pnlCentral.setBorder(BorderFactory.createTitledBorder("Carrinho de Vendas"));

        JPanel pnlInputVenda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlInputVenda.add(new JLabel("Código Produto:"));
        txtCodVenda = new JTextField(5);
        pnlInputVenda.add(txtCodVenda);

        pnlInputVenda.add(new JLabel("Quantidade:"));
        txtQtdVenda = new JTextField("1", 4);
        pnlInputVenda.add(txtQtdVenda);

        btnAdicionar = new JButton("Adicionar ao Carrinho");
        pnlInputVenda.add(btnAdicionar);
        pnlCentral.add(pnlInputVenda, BorderLayout.NORTH);

        // Tabela de Itens
        String[] colunas = {"Item", "Produto", "Qtd", "Preço Unit.", "Subtotal"};
        tableModel = new DefaultTableModel(colunas, 0);
        tabelaItens = new JTable(tableModel);
        pnlCentral.add(new JScrollPane(tabelaItens), BorderLayout.CENTER);

        add(pnlCentral, BorderLayout.CENTER);

        // --- PAINEL LATERAL DIREITO: FINANCEIRO ---
        JPanel pnlDireito = new JPanel(new GridBagLayout());
        pnlDireito.setBorder(BorderFactory.createTitledBorder("Painel Financeiro"));
        pnlDireito.setPreferredSize(new Dimension(280, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new java.awt.Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Subtotal
        gbc.gridx = 0; gbc.gridy = 0; pnlDireito.add(new JLabel("Subtotal:"), gbc);
        txtSubtotal = new JTextField("0.00", 10); txtSubtotal.setEditable(false);
        txtSubtotal.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 1; pnlDireito.add(txtSubtotal, gbc);

        // Desconto (%)
        gbc.gridx = 0; gbc.gridy = 1; pnlDireito.add(new JLabel("Desconto (%):"), gbc);
        txtDescontoPorc = new JTextField("0", 10);
        gbc.gridx = 1; pnlDireito.add(txtDescontoPorc, gbc);

        // Total
        gbc.gridx = 0; gbc.gridy = 2; pnlDireito.add(new JLabel("TOTAL R$:"), gbc);
        txtTotal = new JTextField("0.00", 10); txtTotal.setEditable(false);
        txtTotal.setFont(new Font("Arial", Font.BOLD, 14));
        txtTotal.setForeground(Color.BLUE);
        gbc.gridx = 1; pnlDireito.add(txtTotal, gbc);

        // Valor Pago
        gbc.gridx = 0; gbc.gridy = 3; pnlDireito.add(new JLabel("Valor Pago R$:"), gbc);
        txtValorPago = new JTextField(10);
        txtValorPago.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 1; pnlDireito.add(txtValorPago, gbc);

        // Troco
        gbc.gridx = 0; gbc.gridy = 4; pnlDireito.add(new JLabel("Troco R$:"), gbc);
        txtTroco = new JTextField("0.00", 10); txtTroco.setEditable(false);
        txtTroco.setFont(new Font("Arial", Font.BOLD, 16));
        txtTroco.setForeground(Color.RED);
        gbc.gridx = 1; pnlDireito.add(txtTroco, gbc);

        // Botões de Ação Inferiores do Painel Lateral
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        btnNovaVenda = new JButton("Nova Venda");
        pnlDireito.add(btnNovaVenda, gbc);

        gbc.gridy = 6;
        btnFinalizarVenda = new JButton("Finalizar Venda");
        btnFinalizarVenda.setBackground(new Color(46, 139, 87));
        btnFinalizarVenda.setForeground(Color.WHITE);
        pnlDireito.add(btnFinalizarVenda, gbc);

        gbc.gridy = 7;
        btnCancelarVenda = new JButton("Cancelar Venda");
        btnCancelarVenda.setBackground(Color.LIGHT_GRAY);
        pnlDireito.add(btnCancelarVenda, gbc);

        add(pnlDireito, BorderLayout.EAST);

        // --- CONFIGURAÇÃO DOS EVENTOS (LISTENERS) ---
        configurarEventos();
    }

    private void configurarEventos() {

        btnPesquisar.addActionListener(e -> {
            String termo = txtCodPesquisa.getText();
            Produto p = null;
            try {
                int cod = Integer.parseInt(termo);
                p = controller.buscarProdutoPorCodigo(cod);
            } catch (NumberFormatException ex) {
                p = controller.buscarProdutoPorNome(termo);
            }

            if (p != null) {
                txtNomeProd.setText(p.getNome());
                txtPrecoProd.setText(String.format("%.2f", p.getPreco()));
                txtEstoqueProd.setText(String.valueOf(p.getEstoque()));
            } else {
                JOptionPane.showMessageDialog(this, "Produto não localizado.");
            }
        });

        btnAdicionar.addActionListener(e -> {
            try {
                int codigo = Integer.parseInt(txtCodVenda.getText());
                int qtd = Integer.parseInt(txtQtdVenda.getText());

                String resultado = controller.adicionarItemAVenda(codigo, qtd);
                if (resultado.equals("Sucesso")) {
                    atualizarCarrinhoETotais();
                    txtCodVenda.setText("");
                    txtQtdVenda.setText("1");
                } else {
                    JOptionPane.showMessageDialog(this, resultado, "Aviso", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Preencha Código e Quantidade Corretamente.");
            }
        });

        txtDescontoPorc.addActionListener(e -> atualizarTotais());

        btnFinalizarVenda.addActionListener(e -> {
            try {
                double valorPago = Double.parseDouble(txtValorPago.getText());
                double total = controller.getVendaAtual().calcularTotal();

                if (valorPago < total) {
                    JOptionPane.showMessageDialog(this, "Valor pago é insuficiente!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double desc = Double.parseDouble(txtDescontoPorc.getText());
                controller.aplicarDesconto(desc);

                double troco = controller.finalizarVenda(valorPago);
                txtTroco.setText(String.format("%.2f", troco));

                JOptionPane.showMessageDialog(this, "Venda Realizada com Sucesso!\nTroco: R$ " + String.format("%.2f", troco));
                resetarTela();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Insira um valor pago válido.");
            }
        });

        btnNovaVenda.addActionListener(e -> resetarTela());
        btnCancelarVenda.addActionListener(e -> resetarTela());
    }

    private void atualizarCarrinhoETotais() {
        tableModel.setRowCount(0);
        int contador = 1;
        for (ItemVenda item : controller.getVendaAtual().getItens()) {
            tableModel.addRow(new Object[]{
                    contador++,
                    item.getProduto().getNome(),
                    item.getQuantity(),
                    String.format("%.2f", item.getProduto().getPreco()),
                    String.format("%.2f", item.getSubtotal())
            });
        }

        atualizarTotais();
    }

    private void atualizarTotais() {
        try {
            double desc = Double.parseDouble(txtDescontoPorc.getText());
            controller.aplicarDesconto(desc);
        } catch (NumberFormatException e) {
            controller.aplicarDesconto(0);
        }

        txtSubtotal.setText(String.format("%.2f", controller.getVendaAtual().calcularSubtotal()));
        txtTotal.setText(String.format("%.2f", controller.getVendaAtual().calcularTotal()));
    }

    private void resetarTela() {
        controller.novaVenda();
        tableModel.setRowCount(0);
        txtSubtotal.setText("0.00");
        txtDescontoPorc.setText("0");
        txtTotal.setText("0.00");
        txtValorPago.setText("");
        txtTroco.setText("0.00");
        txtCodPesquisa.setText("");
        txtNomeProd.setText("");
        txtPrecoProd.setText("");
        txtEstoqueProd.setText("");
    }
}