package vista;

import controlador.SistemaAcademico;
import modelo.Horario;

import javax.swing.*;
import java.awt.*;

public class ConsultaHorario extends JFrame {

    private final SistemaAcademico sistema;
    private final JTextField txtSeccion = new JTextField();
    private final JTextArea area = new JTextArea();

    public ConsultaHorario(SistemaAcademico sistema) {
        this.sistema = sistema;

        setTitle("Consulta de horario");
        setSize(520, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel consulta = new JPanel(new BorderLayout(8, 8));
        consulta.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));
        consulta.add(new JLabel("ID de sección:"), BorderLayout.WEST);
        consulta.add(txtSeccion, BorderLayout.CENTER);
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.addActionListener(e -> consultar());
        consulta.add(btnConsultar, BorderLayout.EAST);

        area.setEditable(false);
        setLayout(new BorderLayout());
        add(consulta, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
    }

    private void consultar() {
        try {
            int idSeccion = Integer.parseInt(txtSeccion.getText().trim());
            area.setText("");
            for (Horario horario : sistema.getHorarios()) {
                if (horario.getIdSeccion() == idSeccion) {
                    area.append(horario.getDiaSemana()
                            + " | " + horario.getHoraInicio()
                            + " - " + horario.getHoraFin()
                            + " | Aula: " + horario.getIdAula() + "\n");
                }
            }
            if (area.getText().isEmpty()) {
                area.setText("No hay horarios registrados para esa sección.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un ID válido.");
        }
    }
}
