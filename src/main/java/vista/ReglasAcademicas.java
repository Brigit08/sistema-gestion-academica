package vista;

import controlador.ReglaAcademicaControlador;
import controlador.SistemaAcademico;
import modelo.ReglaAcademica;
import servicio.MotorReglasAcademicas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReglasAcademicas extends JFrame {

    private final SistemaAcademico sistema;
    private final JTextField txtFacultad = new JTextField();
    private final JComboBox<String> cbTipo = new JComboBox<>(new String[]{
            MotorReglasAcademicas.MAX_CREDITOS_REGULAR,
            MotorReglasAcademicas.MAX_CREDITOS_ALTO_RENDIMIENTO,
            MotorReglasAcademicas.PROMEDIO_MINIMO_BONO,
            MotorReglasAcademicas.NOTA_MINIMA_APROBATORIA,
            MotorReglasAcademicas.ASISTENCIA_MINIMA
    });
    private final JTextField txtValor = new JTextField();
    private final JTextField txtDescripcion = new JTextField();
    private final DefaultTableModel modelo;

    public ReglasAcademicas(SistemaAcademico sistema) {
        this.sistema = sistema;

        setTitle("Reglas académicas por facultad");
        setSize(850, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Nueva regla"));
        agregar(formulario, "ID facultad:", txtFacultad);
        agregar(formulario, "Tipo de regla:", cbTipo);
        agregar(formulario, "Valor:", txtValor);
        agregar(formulario, "Descripción:", txtDescripcion);
        JButton registrar = new JButton("Registrar");
        registrar.addActionListener(e -> registrar());
        formulario.add(registrar);

        modelo = new DefaultTableModel(
                new String[]{"ID", "Facultad", "Tipo", "Valor", "Descripción"}, 0);
        JTable tabla = new JTable(modelo);

        JButton actualizar = new JButton("Actualizar lista");
        actualizar.addActionListener(e -> listar());

        setLayout(new BorderLayout(10, 10));
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(actualizar, BorderLayout.SOUTH);
        listar();
    }

    private void agregar(JPanel panel, String etiqueta, JComponent campo) {
        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    private void registrar() {
        try {
            ReglaAcademicaControlador controlador = sistema.getReglaAcademica();
            String mensaje = controlador.registrarRegla(
                    sistema.getReglas().size() + 1,
                    Integer.parseInt(txtFacultad.getText().trim()),
                    (String) cbTipo.getSelectedItem(),
                    Double.parseDouble(txtValor.getText().trim()),
                    txtDescripcion.getText());
            JOptionPane.showMessageDialog(this, mensaje);
            listar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Verifica facultad y valor.");
        }
    }

    private void listar() {
        modelo.setRowCount(0);
        for (ReglaAcademica regla : sistema.getReglas()) {
            modelo.addRow(new Object[]{
                    regla.getIdRegla(), regla.getIdFacultad(), regla.getTipo(),
                    regla.getValor(), regla.getDescripcion()
            });
        }
    }
}
