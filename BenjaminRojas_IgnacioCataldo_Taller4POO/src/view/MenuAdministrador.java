//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI



package view;

import model.*;
import services.SistemaImpl;
import util.FabricaDeUsuarios;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MenuAdministrador extends JFrame {
    
    private JTable tablaDeUsuarios;
    private DefaultTableModel modeloDeTabla;

    public MenuAdministrador(Administrador admin) {
        // Configuración básica
        setTitle("Administración - " + admin.obtenerNombreCompleto());
        setSize(950, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10)); 
        
        // 1. Título
        JLabel lblTitulo = new JLabel("Gestión de Usuarios (Edición Completa)", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. Tabla de Usuarios
        String[] columnas = {"RUT", "Nombre", "Rol", "Correo / Área", "Semestre"};
        modeloDeTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        
        tablaDeUsuarios = new JTable(modeloDeTabla);
        tablaDeUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        actualizarTabla();
        
        add(new JScrollPane(tablaDeUsuarios), BorderLayout.CENTER);

        // 3. Botonera
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        JButton btnCrear = new JButton("Crear Nuevo");
        JButton btnModificar = new JButton("Modificar Datos");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnPass = new JButton("Cambiar Contraseña");
        JButton btnSalir = new JButton("Cerrar Sesión");

        // Acciones
        btnCrear.addActionListener(e -> mostrarOpcionCrear());
        btnModificar.addActionListener(e -> accionModificarCompleto()); // ¡Nuevo método mejorado!
        btnEliminar.addActionListener(e -> accionEliminar());
        btnPass.addActionListener(e -> accionResetPassword());
        
        btnSalir.addActionListener(e -> {
            this.dispose();
            new VentanaLogin().setVisible(true);
        });

        panelBotones.add(btnCrear);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(new JSeparator(SwingConstants.VERTICAL));
        panelBotones.add(btnPass);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.SOUTH);
    }
    
    private void actualizarTabla() {
        modeloDeTabla.setRowCount(0);
        for (Usuario u : SistemaImpl.obtenerInstancia().obtenerListaDeUsuariosRegistrados()) {
            String datoExtra = "";
            String semestre = "-";
            
            if (u instanceof Estudiante) {
                datoExtra = u.obtenerCorreoElectronico();
                semestre = String.valueOf(((Estudiante) u).obtenerSemestre());
            } else if (u instanceof Coordinador) {
                datoExtra = ((Coordinador) u).obtenerArea();
            } else {
                datoExtra = "Admin Sistema";
            }
            
            modeloDeTabla.addRow(new Object[]{
                u.obtenerRutUsuario(), 
                u.obtenerNombreCompleto(), 
                u.obtenerRolEnSistema(), 
                datoExtra,
                semestre
            });
        }
    }

    // --- NUEVO MÉTODO DE MODIFICACIÓN COMPLETA ---
    private void accionModificarCompleto() {
        int row = tablaDeUsuarios.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila primero.");
            return;
        }
        
        String rut = (String) modeloDeTabla.getValueAt(row, 0);
        Usuario u = buscarUsuario(rut);
        
        if (u instanceof Estudiante) {
            modificarEstudiante((Estudiante) u);
        } else if (u instanceof Coordinador) {
            modificarCoordinador((Coordinador) u);
        } else {
            JOptionPane.showMessageDialog(this, "No se puede editar al Administrador principal.");
        }
    }

    private void modificarEstudiante(Estudiante e) {
        // Campos precargados con los datos actuales
        JTextField txtNombre = new JTextField(e.obtenerNombreCompleto());
        JTextField txtCarrera = new JTextField(e.obtenerCarrera());
        JTextField txtSemestre = new JTextField(String.valueOf(e.obtenerSemestre()));
        JTextField txtCorreo = new JTextField(e.obtenerCorreoElectronico());
        
        // Formulario visual
        Object[] formulario = {
            "Editar Nombre:", txtNombre,
            "Editar Carrera:", txtCarrera,
            "Editar Semestre:", txtSemestre,
            "Editar Correo:", txtCorreo
        };

        int opcion = JOptionPane.showConfirmDialog(this, formulario, "Modificar Estudiante", JOptionPane.OK_CANCEL_OPTION);
        
        if (opcion == JOptionPane.OK_OPTION) {
            // Guardar cambios
            e.setNombreCompletoUsuario(txtNombre.getText());
            e.establecerCarrera(txtCarrera.getText());
            e.setCorreoElectronicoUsuario(txtCorreo.getText());
            
            try {
                int sem = Integer.parseInt(txtSemestre.getText());
                e.establecerSemestre(sem);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El semestre debe ser un número.");
            }
            
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Datos del estudiante actualizados.");
        }
    }

    private void modificarCoordinador(Coordinador c) {
        JTextField txtNombre = new JTextField(c.obtenerNombreCompleto());
        String[] areas = {"Sistemas Inteligentes", "Ciberseguridad", "Desarrollo de Software"};
        JComboBox<String> comboArea = new JComboBox<>(areas);
        comboArea.setSelectedItem(c.obtenerArea()); // Seleccionar área actual

        Object[] formulario = {
            "Editar Usuario/Nombre:", txtNombre,
            "Cambiar Área:", comboArea
        };

        if (JOptionPane.showConfirmDialog(this, formulario, "Modificar Coordinador", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            c.setNombreCompletoUsuario(txtNombre.getText());
            c.establecerArea((String) comboArea.getSelectedItem());
            
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Coordinador actualizado.");
        }
    }

    // --- MÉTODOS DE SOPORTE (Crear, Eliminar, etc.) ---

    private void mostrarOpcionCrear() {
        String[] options = {"Estudiante", "Coordinador"};
        int sel = JOptionPane.showOptionDialog(this, "Crear:", "Nuevo", 0, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (sel == 0) crearEstudiante();
        if (sel == 1) crearCoordinador();
    }

    private void crearEstudiante() {
        JTextField r=new JTextField(), n=new JTextField(), c=new JTextField(), s=new JTextField(), m=new JTextField(), p=new JTextField();
        Object[] f = {"RUT:",r,"Nombre:",n,"Carrera:",c,"Semestre:",s,"Correo:",m,"Pass:",p};
        if(JOptionPane.showConfirmDialog(this,f,"Crear Estudiante",2)==0) {
            Usuario u = FabricaDeUsuarios.crearUsuarioEspecifico("estudiante", new String[]{r.getText(),n.getText(),c.getText(),s.getText(),m.getText(),p.getText()});
            if(u!=null) { SistemaImpl.obtenerInstancia().registrarNuevoUsuario(u); actualizarTabla(); }
        }
    }

    private void crearCoordinador() {
        JTextField u=new JTextField(), p=new JTextField();
        JComboBox<String> a = new JComboBox<>(new String[]{"Sistemas Inteligentes","Ciberseguridad","Software"});
        Object[] f = {"Usuario:",u,"Pass:",p,"Área:",a};
        if(JOptionPane.showConfirmDialog(this,f,"Crear Coord",2)==0) {
            Usuario n = FabricaDeUsuarios.crearUsuarioEspecifico("coordinador", new String[]{u.getText(),p.getText(),"Coordinador",(String)a.getSelectedItem()});
            if(n!=null) { SistemaImpl.obtenerInstancia().registrarNuevoUsuario(n); actualizarTabla(); }
        }
    }

    private void accionEliminar() {
        int r = tablaDeUsuarios.getSelectedRow();
        if(r!=-1 && JOptionPane.showConfirmDialog(this,"¿Eliminar?")==0) {
            SistemaImpl.obtenerInstancia().eliminarUsuarioPorRut((String)modeloDeTabla.getValueAt(r,0));
            actualizarTabla();
        }
    }

    private void accionResetPassword() {
        int r = tablaDeUsuarios.getSelectedRow();
        if(r!=-1) {
            String np = JOptionPane.showInputDialog("Nueva Pass:");
            if(np!=null) SistemaImpl.obtenerInstancia().restablecerContrasenia((String)modeloDeTabla.getValueAt(r,0), np);
        }
    }

    private Usuario buscarUsuario(String rut) {
        for (Usuario u : SistemaImpl.obtenerInstancia().obtenerListaDeUsuariosRegistrados())
            if (u.obtenerRutUsuario().equals(rut)) return u;
        return null;
    }
}