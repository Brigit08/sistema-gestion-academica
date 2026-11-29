package principal;

import util.InicializadorDB;
import vista.Inicio;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        InicializadorDB.inicializar();

        SwingUtilities.invokeLater(() -> {
            Inicio ventana = new Inicio();
            ventana.setVisible(true);
        });
    }
}
