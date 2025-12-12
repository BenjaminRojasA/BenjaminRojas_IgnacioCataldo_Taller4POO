//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package view;

import model.*;
import services.SistemaImpl;
import util.VisitorCertificacion;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

public class MenuEstudiante extends JFrame {
    
    private Estudiante estudiante;

    public MenuEstudiante(Estudiante estudianteLogueado) {
        this.estudiante = estudianteLogueado;
        
        setTitle("Portal Estudiante - " + estudiante.obtenerNombreCompleto());
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JLabel lblTitulo = new JLabel("Mi Portal Académico (Datos Reales)", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(lblTitulo, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Perfil y Promedios", crearPanelPerfil());
        tabs.addTab("Malla Curricular", crearPanelMalla());
        tabs.addTab("Inscripción Certificaciones", crearPanelInscripcion());
        tabs.addTab("Mi Progreso", crearPanelProgreso());
        
        add(tabs, BorderLayout.CENTER);

        // Botón Cerrar Sesión
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSalir = new JButton("Cerrar Sesión");
        btnSalir.addActionListener(e -> { this.dispose(); new VentanaLogin().setVisible(true); });
        panelInferior.add(btnSalir);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private JPanel crearPanelPerfil() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Datos Personales Reales
        JPanel pnlDatos = new JPanel(new GridLayout(5, 1));
        pnlDatos.setBorder(new TitledBorder("Información Personal"));
        pnlDatos.add(new JLabel("Nombre: " + estudiante.obtenerNombreCompleto()));
        pnlDatos.add(new JLabel("RUT: " + estudiante.obtenerRutUsuario()));
        pnlDatos.add(new JLabel("Carrera: " + estudiante.obtenerCarrera()));
        pnlDatos.add(new JLabel("Semestre: " + estudiante.obtenerSemestre()));
        pnlDatos.add(new JLabel("Correo: " + estudiante.obtenerCorreoElectronico()));

        // Promedio Real Calculado
        JPanel pnlNotas = new JPanel(new GridLayout(3, 1));
        pnlNotas.setBorder(new TitledBorder("Rendimiento Académico"));
        
        double promedio = SistemaImpl.obtenerInstancia().calcularPromedioGeneral(estudiante.obtenerRutUsuario());
        JLabel lblPGA = new JLabel(String.format("Promedio General (PGA): %.2f", promedio));
        lblPGA.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblPGA.setForeground(new Color(0, 102, 204));
        
        pnlNotas.add(lblPGA);
        pnlNotas.add(new JLabel("Estado: " + (promedio >= 4.0 ? "Aprobado" : "En Riesgo")));

        panel.add(pnlDatos);
        panel.add(pnlNotas);
        return panel;
    }

    private JPanel crearPanelMalla() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel lblRef = new JLabel("Verde: Aprobada | Rojo: Reprobada | Amarillo: Cursando | Gris: Pendiente", SwingConstants.CENTER);
        panel.add(lblRef, BorderLayout.NORTH);

        JPanel pnlSemestres = new JPanel(new GridLayout(0, 3, 10, 10)); // Grid dinámico
        
        // OBTENER MALLA REAL DEL SISTEMA
        List<Object[]> malla = SistemaImpl.obtenerInstancia().obtenerMallaAlumno(estudiante.obtenerRutUsuario());
        
        for (Object[] asignaturaData : malla) {
            String nombre = (String) asignaturaData[0];
            String estado = (String) asignaturaData[1];
            double nota = (double) asignaturaData[2];
            int semestre = (int) asignaturaData[3];
            
            JButton btn = new JButton("<html><center>" + nombre + "<br/>Sem " + semestre + "</center></html>");
            
            // Colores según estado real
            if (estado.equals("Aprobada")) {
                btn.setBackground(new Color(198, 239, 206)); // Verde
                btn.setToolTipText("Aprobada con nota: " + nota);
            } else if (estado.equals("Reprobada")) {
                btn.setBackground(new Color(255, 199, 206)); // Rojo
            } else if (estado.equals("Cursando")) {
                btn.setBackground(new Color(255, 235, 156)); // Amarillo
            } else {
                btn.setBackground(Color.LIGHT_GRAY); // Pendiente
            }

            btn.addActionListener(e -> JOptionPane.showMessageDialog(this, 
                "Asignatura: " + nombre + "\nEstado: " + estado + "\nNota: " + nota));
            
            pnlSemestres.add(btn);
        }

        panel.add(new JScrollPane(pnlSemestres), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelProgreso() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea txtDashboard = new JTextArea();
        txtDashboard.setEditable(false);
        txtDashboard.setBorder(new TitledBorder("Estado de Certificación"));
        
        // Obtener datos reales de registros.txt
        String[] progreso = SistemaImpl.obtenerInstancia().obtenerProgresoCertificacion(estudiante.obtenerRutUsuario());
        
        if (progreso != null) {
            String idCert = progreso[0];
            String avance = progreso[1];
            String estado = progreso[2];
            
            txtDashboard.setText(
                "Certificación Inscrita: " + idCert + "\n" +
                "Estado Actual: " + estado + "\n" +
                "Progreso Global: " + avance + "\n\n" +
                "Utiliza el botón de abajo para ver el detalle con Patrón Visitor."
            );
        } else {
            txtDashboard.setText("No tienes certificaciones inscritas actualmente.");
        }
        
        JButton btnVisitor = new JButton("Analizar Detalle (Visitor)");
        btnVisitor.addActionListener(e -> {
             // Lógica del Visitor (Igual que antes, pero ahora contextualizada)
             if(progreso != null) JOptionPane.showMessageDialog(this, "Ejecutando Visitor para " + progreso[0] + "...");
        });

        panel.add(new JScrollPane(txtDashboard), BorderLayout.CENTER);
        panel.add(btnVisitor, BorderLayout.SOUTH);
        return panel;
    }
    
    private JPanel crearPanelInscripcion() {
        // (Este panel se mantiene igual que la versión anterior, mostrando la lista de certificaciones disponibles)
        JPanel p = new JPanel(new BorderLayout());
        DefaultListModel<String> l = new DefaultListModel<>();
        for(Certificacion c : SistemaImpl.obtenerInstancia().obtenerCertificacionesDisponibles()) l.addElement(c.obtenerNombre());
        p.add(new JScrollPane(new JList<>(l)));
        return p;
    }
}