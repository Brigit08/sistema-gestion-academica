package vista;

import controlador.SistemaAcademico;

import javax.swing.*;
import java.awt.*;

public class Inicio extends JFrame {

    private final SistemaAcademico sistema = new SistemaAcademico();

    public Inicio() {
        setTitle("Sistema de Gestión Académica - UDH");
        setSize(720, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("SISTEMA DE GESTIÓN ACADÉMICA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel botones = new JPanel(new GridLayout(0, 2, 12, 12));
        botones.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        botones.add(crearBoton("Iniciar sesión", e -> new Login(sistema).setVisible(true)));
        botones.add(crearBoton("Gestión de estudiantes",
                e -> new RegistroEstudiantes(sistema).setVisible(true)));
        botones.add(crearBoton("Catálogo de cursos",
                e -> new CatalogoCursos(sistema).setVisible(true)));
        botones.add(crearBoton("Gestión de secciones",
                e -> new GestionSecciones(sistema).setVisible(true)));
        botones.add(crearBoton("Matrícula de estudiantes",
                e -> new MatriculaEstudiante(sistema).setVisible(true)));
        botones.add(crearBoton("Consulta de horario",
                e -> new ConsultaHorario(sistema).setVisible(true)));
        botones.add(crearBoton("Registro de notas",
                e -> new RegistroNotas(sistema).setVisible(true)));
        botones.add(crearBoton("Historial de notas",
                e -> new HistorialNotas(sistema).setVisible(true)));
        botones.add(crearBoton("Registro de asistencia",
                e -> new VentanaRegistroAsistencia(sistema).setVisible(true)));
        botones.add(crearBoton("Reglas académicas",
                e -> new ReglasAcademicas(sistema).setVisible(true)));
        botones.add(crearBoton("Constancias",
                e -> new Constancias(sistema).setVisible(true)));
        botones.add(crearBoton("Reportes",
                e -> new Reportes(sistema).setVisible(true)));

        setLayout(new BorderLayout());
        add(titulo, BorderLayout.NORTH);
        add(botones, BorderLayout.CENTER);
    }

    private JButton crearBoton(String texto, java.awt.event.ActionListener accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(accion);
        return boton;
    }
}
