package vista;

import controlador.MatriculaControlador;
import controlador.SistemaAcademico;
import modelo.Matricula;

import javax.swing.*;
import java.awt.*;

public class MatriculaEstudiante extends JFrame {

    private final MatriculaControlador controlador;
    private final JTextField txtCodigo = new JTextField();
    private final JTextField txtSeccion = new JTextField();
    private final JTextArea area = new JTextArea();

    public MatriculaEstudiante(SistemaAcademico sistema) {
        this(sistema.getMatricula());
    }

    public MatriculaEstudiante(MatriculaControlador controlador) {
        this.controlador = controlador;

        setTitle("Matrícula de estudiantes");
        setSize(620, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos de la matrícula"));
        formulario.add(new JLabel("Código del estudiante:"));
        formulario.add(txtCodigo);
        formulario.add(new JLabel("ID de la sección:"));
        formulario.add(txtSeccion);
        formulario.add(crearBoton("Matricular", e -> matricular()));
        formulario.add(crearBoton("Ver matrículas", e -> listar()));

        area.setEditable(false);
        setLayout(new BorderLayout(10, 10));
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
    }

    private JButton crearBoton(String texto, java.awt.event.ActionListener accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(accion);
        return boton;
    }

    private void matricular() {
        try {
            String mensaje = controlador.matricular(
                    txtCodigo.getText().trim(),
                    Integer.parseInt(txtSeccion.getText().trim()));
            JOptionPane.showMessageDialog(this, mensaje);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID de sección debe ser numérico.");
        }
    }

    private void listar() {
        area.setText("");
        String codigo = txtCodigo.getText().trim();
        for (Matricula matricula : controlador.listarMatriculas()) {
            if (codigo.isEmpty() || matricula.getCodigoEstudiante().equals(codigo)) {
                area.append("Matrícula " + matricula.getIdMatricula()
                        + " | Estudiante: " + matricula.getCodigoEstudiante()
                        + " | Créditos: " + matricula.getTotalCreditos()
                        + " | Estado: " + matricula.getEstado() + "\n");
            }
        }
    }
}
