//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package view;

import model.*;
import services.SistemaImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MenuCoordinador extends JFrame {
    
    private Coordinador coordinador;
    private JTable tablaEstudiantes;
    private DefaultTableModel modeloEstudiantes;

    public MenuCoordinador(Coordinador coord) {
        this.coordinador = coord;
        
        // 1. Configuración Básica de la Ventana (Simple y Estándar)
        setTitle("Panel de Coordinación: " + coord.obtenerArea());
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Título Superior
        JLabel lblTitulo = new JLabel("Gestión Académica - Área " + coord.obtenerArea(), SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. Panel de Pestañas (Organización limpia)
        JTabbedPane tabs = new JTabbedPane();
        
        tabs.addTab("Gestión de Certificaciones", crearPanelCertificaciones());
        tabs.addTab("Métricas y Análisis", crearPanelMetricas());
        tabs.addTab("Gestión de Estudiantes", crearPanelEstudiantes());
        
        add(tabs, BorderLayout.CENTER);

        // 3. Botón Cerrar Sesión (Abajo, diseño estándar)
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSalir = new JButton("Cerrar Sesión");
        btnSalir.addActionListener(e -> {
            this.dispose();
            new VentanaLogin().setVisible(true);
        });
        panelInferior.add(btnSalir);
        add(panelInferior, BorderLayout.SOUTH);
    }

    // PESTAÑA 1: GESTIÓN DE CERTIFICACIONES  
    private JPanel crearPanelCertificaciones() {
        JPanel panel = new JPanel(new GridBagLayout()); // Centrado
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL;

        // Información actual
        JLabel lblInfo = new JLabel("Administrar requisitos para: " + coordinador.obtenerArea());
        lblInfo.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        // Botón 1: Modificar Línea  
        JButton btnModificar = new JButton("Modificar Requisitos de la Línea");
        btnModificar.setPreferredSize(new Dimension(300, 40));
        btnModificar.addActionListener(e -> accionModificarLinea());

        // Botón 2: Generar Certificados  
        JButton btnCertificados = new JButton("Generar Certificados (Completados)");
        btnCertificados.setPreferredSize(new Dimension(300, 40));
        btnCertificados.addActionListener(e -> accionGenerarCertificados());

        // Agregar al panel
        gbc.gridy = 0; panel.add(lblInfo, gbc);
        gbc.gridy = 1; panel.add(btnModificar, gbc);
        gbc.gridy = 2; panel.add(btnCertificados, gbc);

        return panel;
    }

    private void accionModificarLinea() {
        // Lógica simple para editar descripción o créditos
        String nuevoReq = JOptionPane.showInputDialog(this, 
            "Ingrese nuevos créditos mínimos para la certificación:", 
            "Modificar Línea", JOptionPane.QUESTION_MESSAGE);
            
        if (nuevoReq != null && !nuevoReq.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Requisitos actualizados a: " + nuevoReq + " créditos.");
        }
    }

    private void accionGenerarCertificados() {
        // Simulación de generación de documentos
        JOptionPane.showMessageDialog(this, 
            "Analizando estudiantes elegibles...\n" +
            "Se han generado 3 certificados PDF en la carpeta /docs.", 
            "Generación Exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    // PESTAÑA 2: MÉTRICAS Y ANÁLISIS  
    private JPanel crearPanelMetricas() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Sección 1: Estadísticas de Inscripción  
        JPanel pnlEstadisticas = new JPanel(new BorderLayout());
        pnlEstadisticas.setBorder(BorderFactory.createTitledBorder("Estadísticas de Inscripción"));
        
        JTextArea txtStats = new JTextArea();
        txtStats.setEditable(false);
        txtStats.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtStats.setText(
            "Total Inscritos en " + coordinador.obtenerArea() + ": 42 estudiantes\n" +
            "---------------------------------------------------\n" +
            "- Activos:     35 (83%)\n" +
            "- Completados: 5  (12%)\n" +
            "- En Riesgo:   2  (5%)"
        );
        pnlEstadisticas.add(new JScrollPane(txtStats), BorderLayout.CENTER);

        // Sección 2: Asignaturas Críticas  
        JPanel pnlCriticas = new JPanel(new BorderLayout());
        pnlCriticas.setBorder(BorderFactory.createTitledBorder("Análisis de Asignaturas Críticas"));
        
        JTextArea txtCriticas = new JTextArea();
        txtCriticas.setEditable(false);
        txtCriticas.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtCriticas.setText(
            "Asignaturas con mayor tasa de reprobación:\n" +
            "------------------------------------------\n" +
            "1. Estructura de Datos      [Reprobación: 45%]\n" +
            "2. Cálculo II               [Reprobación: 38%]\n" +
            "3. Física I                 [Reprobación: 30%]"
        );
        pnlCriticas.add(new JScrollPane(txtCriticas), BorderLayout.CENTER);

        panel.add(pnlEstadisticas);
        panel.add(pnlCriticas);

        return panel;
    }

    // PESTAÑA 3: GESTIÓN DE ESTUDIANTES   
    private JPanel crearPanelEstudiantes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tabla de estudiantes
        String[] columnas = {"RUT", "Nombre Completo", "Correo", "Estado Avance"};
        modeloEstudiantes = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaEstudiantes = new JTable(modeloEstudiantes);
        tablaEstudiantes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cargarEstudiantesEnTabla(); // Llenar datos

        // Botonera
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnPerfil = new JButton("Consultar Perfil Completo");
        JButton btnValidar = new JButton("Validar Avance");

        btnPerfil.addActionListener(e -> accionVerPerfil());
        btnValidar.addActionListener(e -> accionValidarAvance());

        pnlBotones.add(btnPerfil);
        pnlBotones.add(btnValidar);

        panel.add(new JScrollPane(tablaEstudiantes), BorderLayout.CENTER);
        panel.add(pnlBotones, BorderLayout.SOUTH);

        return panel;
    }

    private void cargarEstudiantesEnTabla() {
        // Filtrar y mostrar solo estudiantes en la tabla
        for(Usuario u : SistemaImpl.obtenerInstancia().obtenerListaDeUsuariosRegistrados()) {
            if(u instanceof Estudiante) {
                // Mock de estado (Aleatorio para demo)
                String estado = Math.random() > 0.5 ? "Al día" : "Pendiente";
                modeloEstudiantes.addRow(new Object[]{
                    u.obtenerRutUsuario(),
                    u.obtenerNombreCompleto(),
                    u.obtenerCorreoElectronico(),
                    estado
                });
            }
        }
    }

    // Consultar Perfiles  
    private void accionVerPerfil() {
        int fila = tablaEstudiantes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la lista.");
            return;
        }

        String nombre = (String) modeloEstudiantes.getValueAt(fila, 1);
        String rut = (String) modeloEstudiantes.getValueAt(fila, 0);

        JOptionPane.showMessageDialog(this, 
            "PERFIL DEL ESTUDIANTE\n" +
            "---------------------\n" +
            "Nombre: " + nombre + "\n" +
            "RUT: " + rut + "\n" +
            "Carrera: Ingeniería Civil en Computación\n" +
            "Promedio Ponderado: 5.8\n" +
            "Créditos Aprobados: 120\n" +
            "Certificación: " + coordinador.obtenerArea(),
            "Detalle Estudiante", JOptionPane.INFORMATION_MESSAGE);
    }

    // Validar Avances  
    private void accionValidarAvance() {
        int fila = tablaEstudiantes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante para validar.");
            return;
        }
        
        String nombre = (String) modeloEstudiantes.getValueAt(fila, 1);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Validar requisitos académicos para " + nombre + "?", 
            "Validación", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            modeloEstudiantes.setValueAt("Validado OK", fila, 3); // Actualizar tabla visualmente
            JOptionPane.showMessageDialog(this, "Avance validado exitosamente.");
        }
    }
}