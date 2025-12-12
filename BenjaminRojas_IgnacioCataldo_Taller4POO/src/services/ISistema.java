package services;

import model.Usuario;
import model.Certificacion;
import java.util.List;

 
public interface ISistema {
 
    Usuario iniciarSesionUsuario(String identificadorUsuario, String contraseniaUsuario);
 
    List<Usuario> obtenerListaDeUsuariosRegistrados();
 
    void registrarNuevoUsuario(Usuario nuevoUsuario);
 
    void eliminarUsuarioPorRut(String rutUsuarioAEliminar);
 
    void restablecerContrasenia(String rutUsuario, String nuevaContrasenia);
 
    double calcularPromedioGeneral(String rutEstudiante);
 
    void cargarDatosFalsosParaPruebas();
    List<Certificacion> obtenerCertificacionesDisponibles();

	List<Object[]> obtenerMallaAlumno(String rut);

	String[] obtenerProgresoCertificacion(String rut);
}