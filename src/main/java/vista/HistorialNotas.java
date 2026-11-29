package vista;

import controlador.NotaControlador;
import controlador.SistemaAcademico;
import modelo.HistorialNota;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HistorialNotas extends JFrame {

    private final NotaControlador controlador;
    private final JTextField txtNota = new JTextField();
    private final DefaultTableModel modelo;

    public HistorialNotas(SistemaAcademico sistema) {
        this(sistema.getNota());
    }

    public HistorialNotas(NotaControlador controlador) {
        this.controlador = controlador;

        setTitle("Historial auditable de notas");
        setSize(820, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel consulta = new JPanel(new BorderLayout(8, 8));
        consulta.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));
        consulta.add(new JLabel("ID de nota:"), BorderLayout.WEST);
        consulta.add(txtNota, BorderLayout.CENTER);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscar());
        consulta.add(btnBuscar, BorderLayout.EAST);

        modelo = new DefaultTableModel(
                new String[]{"ID", "Nota anterior", "Nota nueva", "Usuario", "Fecha", "Motivo"}, 0);
        JTable tabla = new JTable(modelo);

        setLayout(new BorderLayout());
        add(consulta, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void buscar() {
        try {
            modelo.setRowCount(0);
            for (HistorialNota registro : controlador.historialDe(
                    Integer.parseInt(txtNota.getText().trim()))) {
                modelo.addRow(new Object[]{
                        registro.getIdHistorial(),
                        registro.getValorAnterior(),
                        registro.getValorNuevo(),
                        registro.getIdUsuario(),
                        registro.getFechaCambio(),
                        registro.getMotivo()
                });
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un ID válido.");
        }
    }
}
