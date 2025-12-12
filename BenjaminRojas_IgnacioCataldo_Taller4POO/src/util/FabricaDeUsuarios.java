package util;
import model.*;

public class FabricaDeUsuarios {
    
    public static Usuario crearUsuarioEspecifico(String tipoDeUsuario, String[] datos) {
        // Normalizamos el tipo de usuario a minúsculas para evitar errores
        String tipo = tipoDeUsuario.trim().toLowerCase();
        
        // Manejo del caso "Admin" vs "Administrador" del usuarios.txt
        if (tipo.equals("admin") || tipo.equals("administrador")) {
            // usuarios.txt: usuario;password;Rol
            return new Administrador(datos[0], datos[1]);
        }
        
        else if (tipo.equals("coordinador")) {
            // usuarios.txt: usuario;password;Rol;Area
            // Ejemplo: coord.is;coord123;Coordinador;Sistemas Inteligentes
            if (datos.length >= 4) {
                return new Coordinador(datos[0], datos[1], datos[3]);
            }
        }
        
        else if (tipo.equals("estudiante")) {
            // estudiantes.txt: RUT;Nombre;Carrera;Semestre;Correo;Pass
            // Ejemplo: 12345678-9;Juan...;Ing...;5;juan...@...;contraseña123
            if (datos.length >= 6) {
                String rut = datos[0];
                String nombre = datos[1];
                String carrera = datos[2];
                int semestre = 0;
                try {
                    semestre = Integer.parseInt(datos[3].trim());
                } catch (NumberFormatException e) {
                    semestre = 1; // Valor por defecto si falla
                }
                String correo = datos[4];
                String pass = datos[5];
                
                return new Estudiante(rut, nombre, carrera, semestre, correo, pass);
            }
        }
        
        return null;
    }
}