import java.io.*;
import java.util.ArrayList;

public class Archivos {
    
    public static final String ARCHIVO_USUARIOS     = "datos/usuarios.txt";
    public static final String ARCHIVO_LABORATORIOS = "datos/laboratorios.txt";
    public static final String ARCHIVO_RESERVAS     = "datos/reservas.txt";
    
    
    public static void guardarUsuarios(ArrayList<Usuario> lista) {
        try {
            new File("datos").mkdirs();
            
            PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_USUARIOS));
            for (Usuario u : lista) {
                pw.println(u.toTexto());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar usuarios: " + e.getMessage());
        }
    }
    
    public static ArrayList<Usuario> cargarUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<>();
        File archivo = new File(ARCHIVO_USUARIOS);
        
        if (!archivo.exists()) return lista; 
        
        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length >= 4) {
                    lista.add(new Usuario(partes[0], partes[1], partes[2], partes[3]));
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al cargar usuarios: " + e.getMessage());
        }
        return lista;
    }
    
    
    public static void guardarLaboratorios(ArrayList<Laboratorio> lista) {
        try {
            new File("datos").mkdirs();
            PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_LABORATORIOS));
            for (Laboratorio l : lista) {
                pw.println(l.toTexto());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar laboratorios: " + e.getMessage());
        }
    }
    
    public static ArrayList<Laboratorio> cargarLaboratorios() {
        ArrayList<Laboratorio> lista = new ArrayList<>();
        File archivo = new File(ARCHIVO_LABORATORIOS);
        
        if (!archivo.exists()) return lista;
        
        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length >= 5) {
                    lista.add(new Laboratorio(partes[0], partes[1], 
                              Integer.parseInt(partes[2]), partes[3], partes[4]));
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al cargar laboratorios: " + e.getMessage());
        }
        return lista;
    }
    
    
    public static void guardarReservas(ArrayList<Reserva> lista) {
        try {
            new File("datos").mkdirs();
            PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_RESERVAS));
            for (Reserva r : lista) {
                pw.println(r.toTexto());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar reservas: " + e.getMessage());
        }
    }
    
    public static ArrayList<Reserva> cargarReservas() {
        ArrayList<Reserva> lista = new ArrayList<>();
        File archivo = new File(ARCHIVO_RESERVAS);
        
        if (!archivo.exists()) return lista;
        
        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length >= 6) {
                    lista.add(new Reserva(Integer.parseInt(partes[0]), 
                              partes[1], partes[2], partes[3], partes[4], partes[5]));
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al cargar reservas: " + e.getMessage());
        }
        return lista;
    }
}
