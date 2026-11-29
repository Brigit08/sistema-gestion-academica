package vista;

import controlador.NotaControlador;
import controlador.SistemaAcademico;
import modelo.Nota;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RegistroNotas extends JFrame {

    private final NotaControlador controlador;

    private final JTextField id = new JTextField();
    private final JTextField detalle = new JTextField();
    private final JTextField tipo = new JTextField();
    private final JTextField valor = new JTextField();
    private final JTextField peso = new JTextField();
    private final JTextField nuevoValor = new JTextField();
    private final JTextField usuario = new JTextField();
    private final JTextField motivo = new JTextField();

    private final DefaultTableModel modelo;

    public RegistroNotas(SistemaAcademico sistema) {
        this(sistema.getNota());
    }

    public RegistroNotas() {
        this(new NotaControlador());
    }

    public RegistroNotas(NotaControlador controlador) {
        this.controlador = controlador;

        setTitle("Registro de Notas");
        setSize(800, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos de la nota"));
        agregarCampo(formulario, "ID Nota:", id);
        agregarCampo(formulario, "ID Detalle:", detalle);
        agregarCampo(formulario, "Tipo de evaluación:", tipo);
        agregarCampo(formulario, "Valor:", valor);
        agregarCampo(formulario, "Peso:", peso);
        agregarCampo(formulario, "Nuevo valor:", nuevoValor);
        agregarCampo(formulario, "ID usuario:", usuario);
        agregarCampo(formulario, "Motivo del cambio:", motivo);

        JButton registrar = new JButton("Registrar");
        JButton listar = new JButton("Listar");
        JButton modificar = new JButton("Modificar");

        JPanel botones = new JPanel();
        botones.add(registrar);
        botones.add(listar);
        botones.add(modificar);

        modelo = new DefaultTableModel(
                new String[]{"ID Nota", "ID Detalle", "Evaluación", "Valor", "Peso"}, 0);
        JTable tabla = new JTable(modelo);

        registrar.addActionListener(e -> registrar());
        listar.addActionListener(e -> listar());
        modificar.addActionListener(e -> modificar());

        setLayout(new BorderLayout(10, 10));
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }

    private void agregarCampo(JPanel panel, String etiqueta, JTextField campo) {
        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    private void registrar() {
        try {
            String mensaje = controlador.registrarNota(
                    Integer.parseInt(id.getText()),
                    Integer.parseInt(detalle.getText()),
                    tipo.getText(),
                    Double.parseDouble(valor.getText()),
                    Double.parseDouble(peso.getText()));
            JOptionPane.showMessageDialog(this, mensaje);
            listar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Verifica los datos numéricos.");
        }
    }

    private void listar() {
        modelo.setRowCount(0);
        for (Nota nota : controlador.listarNotas()) {
            modelo.addRow(new Object[]{
                    nota.getIdNota(), nota.getIdDetalle(), nota.getTipoEvaluacion(),
                    nota.getValor(), nota.getPeso()
            });
        }
    }

    private void modificar() {
        try {
            String mensaje = controlador.modificarNota(
                    Integer.parseInt(id.getText()),
                    Double.parseDouble(nuevoValor.getText()),
                    Integer.parseInt(usuario.getText()),
                    motivo.getText());
            JOptionPane.showMessageDialog(this, mensaje);
            listar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Verifica el ID, el valor y el usuario.");
        }
    }
}
