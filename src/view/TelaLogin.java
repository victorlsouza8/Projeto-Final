package view;

import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JDialog {
    private JTextField txtUsuario;
    private JPasswordField txtSenha;
    private boolean autenticado = false;

    public TelaLogin(Frame parent) {
        super(parent, "Login do Operador", true);
        setSize(300, 150);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel(" Operador:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel(" Senha:"));
        txtSenha = new JPasswordField();
        add(txtSenha);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.addActionListener(e -> {
            if(txtUsuario.getText().equals("Xandão") && new String(txtSenha.getPassword()).equals("2007")) {
                autenticado = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuário ou Senha incorretos!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        add(btnEntrar);
    }

    public boolean isAutenticado() { return autenticado; }
}