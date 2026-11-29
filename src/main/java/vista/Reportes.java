package vista;

import controlador.SistemaAcademico;
import servicio.GeneradorReportes;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Reportes extends JFrame {

    private final SistemaAcademico sistema;
    private final JTextField txtCodigo = new JTextField();
    private final JTextArea area = new JTextArea();

    public Reportes(SistemaAcademico sistema) {
        this.sistema = sistema;

        setTitle("Reportes académicos");
        setSize(760, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel consulta = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        consulta.add(new JLabel("Código del estudiante:"));
        consulta.add(txtCodigo);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        botones.add(crearBoton("Notas por estudiante", e -> reporteNotas()));
        botones.add(crearBoton("Asistencia por estudiante", e -> reporteAsistencia()));
        botones.add(crearBoton("Ocupación de secciones", e -> reporteOcupacion()));

        area.setEditable(false);
        setLayout(new BorderLayout());
        add(consulta, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }

    private JButton crearBoton(String texto, java.awt.event.ActionListener accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(accion);
        return boton;
    }

    private void reporteNotas() {
        GeneradorReportes generador = sistema.getGeneradorReportes();
        List<String> filas = generador.notasPorEstudiante(
                txtCodigo.getText().trim(),
                sistema.getMatriculas(), sistema.getDetalles(),
                sistema.getSecciones(), sistema.getCursos(), sistema.getNotas());
        mostrar("Curso|Sección|Promedio", filas, generador);
    }

    private void reporteAsistencia() {
        GeneradorReportes generador = sistema.getGeneradorReportes();
        List<String> filas = generador.asistenciaPorEstudiante(
                txtCodigo.getText().trim(), sistema.getAsistencias());
        mostrar("Fecha|Estado", filas, generador);
    }

    private void reporteOcupacion() {
        GeneradorReportes generador = sistema.getGeneradorReportes();
        List<String> filas = generador.ocupacionSecciones(
                sistema.getSecciones(), sistema.getDetalles());
        mostrar("Sección|Cupo|Ocupado|Disponible", filas, generador);
    }

    private void mostrar(String cabecera, List<String> filas, GeneradorReportes generador) {
        area.setText(cabecera + System.lineSeparator()
                + generador.aCsv(filas));
        if (filas.isEmpty()) {
            area.setText("No hay datos para el reporte.");
        }
    }
}
