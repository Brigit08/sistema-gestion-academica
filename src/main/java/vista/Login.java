package vista;

import controlador.LoginControlador;
import controlador.SistemaAcademico;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private final LoginControlador controlador;
    private final JTextField txtUsuario = new JTextField();
    private final JPasswordField txtClave = new JPasswordField();

    public Login(SistemaAcademico sistema) {
        this(sistema.getLogin());
    }

    public Login(LoginControlador controlador) {
        this.controlador = controlador;

        setTitle("Inicio de sesión");
        setSize(380, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        formulario.add(new JLabel("Usuario:"));
        formulario.add(txtUsuario);
        formulario.add(new JLabel("Clave:"));
        formulario.add(txtClave);
        formulario.add(new JLabel(""));
        formulario.add(crearBoton("Ingresar", e -> ingresar()));

        add(formulario, BorderLayout.CENTER);
    }

    private JButton crearBoton(String texto, java.awt.event.ActionListener accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(accion);
        return boton;
    }

    private void ingresar() {
        String clave = new String(txtClave.getPassword());
        Usuario usuario = controlador.iniciarSesion(txtUsuario.getText(), clave);
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "Usuario o clave incorrectos.");
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Bienvenido, " + usuario.getUsername()
                        + " (" + usuario.getRol() + ")");
        dispose();
    }
}
