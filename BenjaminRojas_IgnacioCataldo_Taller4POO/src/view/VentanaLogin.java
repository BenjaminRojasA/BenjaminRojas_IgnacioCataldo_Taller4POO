package view;

import services.SistemaImpl;
import model.*;
import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {
    
    private JTextField campoTextoUsuario;
    private JPasswordField campoContraseniaUsuario;
    
    public VentanaLogin() {
        setTitle("AcademiCore - Inicio de Sesión");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        
        JPanel panelPrincipalLogin = new JPanel(new GridLayout(4, 1, 10, 10));
        panelPrincipalLogin.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel etiquetaTitulo = new JLabel("Bienvenido al Sistema", SwingConstants.CENTER);
        etiquetaTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        
        campoTextoUsuario = new JTextField();
        campoTextoUsuario.setBorder(BorderFactory.createTitledBorder("Usuario o Correo Institucional"));
        
        campoContraseniaUsuario = new JPasswordField();
        campoContraseniaUsuario.setBorder(BorderFactory.createTitledBorder("Contraseña de Acceso"));
        
        JButton botonIniciarSesion = new JButton("INGRESAR");
        botonIniciarSesion.setBackground(new Color(70, 130, 180));
        botonIniciarSesion.setForeground(Color.WHITE);
        
        // Acción del botón
        botonIniciarSesion.addActionListener(evento -> ejecutarLogicaLogin());
        
        panelPrincipalLogin.add(etiquetaTitulo);
        panelPrincipalLogin.add(campoTextoUsuario);
        panelPrincipalLogin.add(campoContraseniaUsuario);
        panelPrincipalLogin.add(botonIniciarSesion);
        
        add(panelPrincipalLogin);
    }
    
    private void ejecutarLogicaLogin() {
        String usuarioIngresado = campoTextoUsuario.getText();
        String contraseniaIngresada = new String(campoContraseniaUsuario.getPassword());
        
        Usuario usuarioValidado = SistemaImpl.obtenerInstancia().iniciarSesionUsuario(usuarioIngresado, contraseniaIngresada);
        
        if (usuarioValidado != null) {
            this.dispose(); // Cerrar ventana actual
            abrirMenuCorrespondiente(usuarioValidado);
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas. Intente nuevamente.", "Error de Acceso", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void abrirMenuCorrespondiente(Usuario usuario) {
        if (usuario instanceof Administrador) {
            new MenuAdministrador((Administrador) usuario).setVisible(true);
        } else if (usuario instanceof Coordinador) {
            new MenuCoordinador((Coordinador) usuario).setVisible(true);
        } else if (usuario instanceof Estudiante) {
            new MenuEstudiante((Estudiante) usuario).setVisible(true);
        }
    }
}