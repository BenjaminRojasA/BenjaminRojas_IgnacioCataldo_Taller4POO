//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI




import view.VentanaLogin;
import javax.swing.SwingUtilities;

/**
 * Clase principal que inicia la aplicación.
 * Integrante 1: [Tu Nombre] - [Tu RUT]
 * Integrante 2: [Nombre Compañero] - [RUT]
 */
public class App {
    
    public static void main(String[] args) {
        System.out.println("Iniciando Sistema AcademiCore v2.0...");
        
        // Lanzar la interfaz gráfica en el hilo seguro de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaLogin ventanaPrincipal = new VentanaLogin();
            ventanaPrincipal.setVisible(true);
        });
    }
}
