
//Benjamin Andres Rojas Aguilera - 220860167 - ICCI
//Ignacio Nicolas Cataldo Landeros - 219448082 - ICCI 



package services;

import model.*;
import util.FabricaDeUsuarios;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class SistemaImpl implements ISistema {
    
    private static SistemaImpl instancia;
    private List<Usuario> usuarios;
    private List<Certificacion> certificaciones;
    
    // Listas para datos académicos REALES
    private List<Asignatura> catalogoAsignaturas;
    private List<RegistroNota> registroNotas;
    private Map<String, String[]> progresoCertificaciones; 

    private SistemaImpl() {
        this.usuarios = new ArrayList<>();
        this.certificaciones = new ArrayList<>();
        this.catalogoAsignaturas = new ArrayList<>();
        this.registroNotas = new ArrayList<>();
        this.progresoCertificaciones = new HashMap<>();
        
        cargarDatosDesdeArchivos(); 
    }

    public static SistemaImpl obtenerInstancia() {
        if (instancia == null) instancia = new SistemaImpl();
        return instancia;
    }

    private void cargarDatosDesdeArchivos() {
        // 1. Cargar Usuarios
        leerArchivoUsuarios();
        leerArchivoEstudiantes();

        // 2. Cargar Certificaciones (Lógica fija según PDF)
        certificaciones.add(new CertificacionInteligente());
        certificaciones.add(new CertificacionCiberseguridad());
        certificaciones.add(new CertificacionSoftware());

        // 3. Cargar Cursos y Notas (¡AQUÍ ESTÁ LA SOLUCIÓN AL PROBLEMA VISUAL!)
        leerArchivoCursos();
        leerArchivoNotas();
        leerArchivoRegistros();
    }

    // --- LECTURA DE CURSOS.TXT ---
    private void leerArchivoCursos() {
        // Formato: NRC;Nombre;Semestre;Créditos;Área;Prerrequisitos
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("cursos.txt"), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length >= 5) {
                    String codigo = partes[0];
                    String nombre = partes[1];
                    int semestre = Integer.parseInt(partes[2].trim());
                    int creditos = Integer.parseInt(partes[3].trim());
                    String area = partes[4];
                    
                    catalogoAsignaturas.add(new Asignatura(codigo, nombre, semestre, creditos, area));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error leyendo cursos.txt (o archivo no encontrado): " + e.getMessage());
            // Carga de respaldo mínima para que no crashee si falta el archivo
            catalogoAsignaturas.add(new Asignatura("DCCB-00141", "Cálculo I (Respaldo)", 1, 6, "General"));
        }
    }

    // --- LECTURA DE NOTAS.TXT ---
    private void leerArchivoNotas() {
        // Formato: RUT;CódigoAsignatura;Calificación;Estado;Semestre
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("notas.txt"), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length >= 4) {
                    String rut = partes[0];
                    String codigo = partes[1];
                    double nota = Double.parseDouble(partes[2].trim());
                    String estado = partes[3];
                    
                    registroNotas.add(new RegistroNota(rut, codigo, nota, estado));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error leyendo notas.txt: " + e.getMessage());
        }
    }
    
    // --- LECTURA DE REGISTROS.TXT (Certificaciones) ---
    private void leerArchivoRegistros() {
        // Formato: RUT;ID_Cert;Fecha;Estado;Progreso
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("registros.txt"), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length >= 5) {
                    String rut = partes[0];
                    String idCert = partes[1];
                    String estado = partes[3];
                    String progreso = partes[4] + "%"; // Le agregamos el % visual
                    
                    progresoCertificaciones.put(rut, new String[]{idCert, progreso, estado});
                }
            }
        } catch (Exception e) {
            System.err.println("Error registros.txt: " + e.getMessage());
        }
    }

    // --- LECTURA DE USUARIOS Y ESTUDIANTES ---
    private void leerArchivoUsuarios() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("usuarios.txt"), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(";");
                if (p.length >= 3) {
                    Usuario u = FabricaDeUsuarios.crearUsuarioEspecifico(p[2], p);
                    if(u != null) usuarios.add(u);
                }
            }
        } catch (IOException e) {}
    }

    private void leerArchivoEstudiantes() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("estudiantes.txt"), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(";");
                if (p.length >= 6) {
                    Usuario u = FabricaDeUsuarios.crearUsuarioEspecifico("estudiante", p);
                    if(u != null) usuarios.add(u);
                }
            }
        } catch (IOException e) {}
    }

    // --- LOGICA DE NEGOCIO ---

    @Override
    public List<Object[]> obtenerMallaAlumno(String rut) {
        List<Object[]> malla = new ArrayList<>();
        
        // Recorremos TODAS las asignaturas del catálogo cargado
        for (Asignatura asig : catalogoAsignaturas) {
            String estado = "Pendiente";
            double nota = 0.0;
            
            // Buscamos si hay nota registrada para este alumno en esta asignatura
            for (RegistroNota reg : registroNotas) {
                if (reg.obtenerRut().equals(rut) && reg.obtenerCodigoAsignatura().equals(asig.obtenerCodigo())) {
                    estado = reg.obtenerEstado();
                    nota = reg.obtenerCalificacion();
                    // Ojo: Si hay varias notas (ej: reprobó y luego aprobó), 
                    // idealmente deberíamos buscar la más reciente o la aprobada.
                    // Aquí simplificamos tomando la última que encuentre en el archivo o la que sea "Aprobada"
                    if (estado.equalsIgnoreCase("Aprobada") || estado.equalsIgnoreCase("Cursando")) {
                        break; 
                    }
                }
            }
            malla.add(new Object[]{asig.obtenerNombre(), estado, nota, asig.obtenerSemestre()});
        }
        
        // Ordenar por semestre para que se vea ordenado en la malla
        malla.sort((a, b) -> (int)a[3] - (int)b[3]);
        return malla;
    }

    @Override
    public double calcularPromedioGeneral(String rut) {
        double suma = 0;
        int count = 0;
        for(RegistroNota r : registroNotas) {
            if(r.obtenerRut().equals(rut) && !r.obtenerEstado().equalsIgnoreCase("Cursando")) {
                suma += r.obtenerCalificacion();
                count++;
            }
        }
        return count > 0 ? suma/count : 0.0;
    }
    
    // Resto de métodos getters/setters...
    @Override public String[] obtenerProgresoCertificacion(String rut) { return progresoCertificaciones.get(rut); }
    @Override public Usuario iniciarSesionUsuario(String id, String pass) {
        for(Usuario u : usuarios) {
            boolean match = (u instanceof Estudiante) ? u.obtenerCorreoElectronico().equalsIgnoreCase(id) : u.obtenerNombreCompleto().equalsIgnoreCase(id);
            if(match && u.obtenerContrasenia().equals(pass)) return u;
        }
        return null;
    }
    @Override public List<Usuario> obtenerListaDeUsuariosRegistrados() { return usuarios; }
    @Override public void registrarNuevoUsuario(Usuario u) { usuarios.add(u); }
    @Override public void eliminarUsuarioPorRut(String r) { usuarios.removeIf(u -> u.obtenerRutUsuario().equals(r)); }
    @Override public void restablecerContrasenia(String r, String p) { for(Usuario u:usuarios) if(u.obtenerRutUsuario().equals(r)) u.setContraseniaAccesoUsuario(p); }
    @Override public List<Certificacion> obtenerCertificacionesDisponibles() { return certificaciones; }

	@Override
	public void cargarDatosFalsosParaPruebas() {
		// TODO Auto-generated method stub
		
	}
}