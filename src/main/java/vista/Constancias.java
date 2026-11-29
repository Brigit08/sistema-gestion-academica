package vista;

import controlador.ConstanciaControlador;
import controlador.SistemaAcademico;
import modelo.Constancia;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Constancias extends JFrame {

    private final ConstanciaControlador controlador;
    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtTipo = new JTextField();
    private final JTextField txtVerificar = new JTextField();
    private final DefaultTableModel modelo;

    public Constancias(SistemaAcademico sistema) {
        this(sistema.getConstancia());
    }

    public Constancias(ConstanciaControlador controlador) {
        this.controlador = controlador;

        setTitle("Emisión de constancias");
        setSize(820, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos de la constancia"));
        agregar(formulario, "Código del estudiante:", txtCodigo);
        agregar(formulario, "Tipo:", txtTipo);
        agregar(formulario, "Código a verificar:", txtVerificar);
        JButton emitir = new JButton("Emitir");
        emitir.addActionListener(e -> emitir());
        JButton verificar = new JButton("Verificar");
        verificar.addActionListener(e -> verificar());
        formulario.add(emitir);
        formulario.add(verificar);

        modelo = new DefaultTableModel(
                new String[]{"ID", "Estudiante", "Tipo", "Fecha", "Código de verificación"}, 0);
        JTable tabla = new JTable(modelo);

        JButton listar = new JButton("Listar constancias");
        listar.addActionListener(e -> listar());

        setLayout(new BorderLayout(10, 10));
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(listar, BorderLayout.SOUTH);
        listar();
    }

    private void agregar(JPanel panel, String etiqueta, JComponent campo) {
        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    private void emitir() {
        String mensaje = controlador.registrarConstancia(
                txtCodigo.getText().trim(), txtTipo.getText().trim());
        JOptionPane.showMessageDialog(this, mensaje);
        listar();
    }

    private void verificar() {
        boolean valido = controlador.verificarCodigo(txtVerificar.getText().trim());
        JOptionPane.showMessageDialog(this,
                valido ? "El código es válido." : "El código no es válido.");
    }

    private void listar() {
        modelo.setRowCount(0);
        for (Constancia constancia : controlador.listarConstancias()) {
            modelo.addRow(new Object[]{
                    constancia.getIdConstancia(),
                    constancia.getCodigoEstudiante(),
                    constancia.getTipo(),
                    constancia.getFechaEmision(),
                    constancia.getCodigoVerificacion()
            });
        }
    }
}
