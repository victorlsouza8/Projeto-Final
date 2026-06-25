import view.TelaLogin;
import view.TelaPDV;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            TelaLogin login = new TelaLogin(null);
            login.setVisible(true);

            if (login.isAutenticado()) {
                // Se o login estiver correto (Xandão/ 2007), abre o PDV
                new TelaPDV().setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}