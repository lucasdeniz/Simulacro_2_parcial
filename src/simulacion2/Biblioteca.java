
package simulacion2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Biblioteca implements Exportable{
    Scanner entrada = new Scanner(System.in);
    private String nombreArchivo = "reporte_prestamos.txt";
    
    private Repositorio<Libro> libros;
    private Repositorio<Socio> socios;
    private Repositorio<Prestamo> prestamos;
    
    HashMap<String, Libro> mapaLibros;
    HashMap<String, Socio> mapaSocios;
    HashMap<Libro, Prestamo> mapaPrestamos;
    //private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        libros = new Repositorio<>();
        socios = new Repositorio<>();
        prestamos = new Repositorio<>();
        mapaLibros = new HashMap<>();
        mapaSocios = new HashMap<>();
        mapaPrestamos = new HashMap<>();
    }
    
    private Libro crearLibro(){
        String titulo;
        String codigo;
        String autor;
        int anioPublicacion;
        
        do{
            System.out.println("INGRESE EL TITULO: ");
            titulo = entrada.nextLine().trim();
       
        }while(titulo.isBlank() || titulo.isEmpty());
        
        do{
            System.out.println("INGRESE EL ISBN: ");
            codigo = entrada.nextLine();
            
        }while(codigo.isBlank() || codigo.isEmpty());
        
        do{
            System.out.println("INGRESE EL AUTOR: ");
            autor = entrada.nextLine();
            
        }while(autor.isBlank() || autor.isEmpty());
        
        do{
            System.out.println("INGRESE EL ANIO DE PUBLICACION: ");
            anioPublicacion = entrada.nextInt();
            entrada.nextLine();
            
            
        }while(anioPublicacion <= 0 );
        
        Libro libro = new Libro(codigo, titulo, autor, anioPublicacion);
        
        return libro;
    }
    
    public boolean registrarLibro(){
        
        Libro libroAgregar = crearLibro();
        
        if(libros.agregar(libroAgregar)){
            mapaLibros.put(libroAgregar.getCodigo(), libroAgregar);
            return true;
        }
        
        return false;
    }
    
    public void listarLibros(){
        System.out.println("\n======= LIBROS =======");
        libros.listar();
        System.out.println("======================\n");
    }
    
    public void buscarLibroPorCodigo(String isbn){
        Libro libroEncontrado = libros.buscar(buscarPorCodigo(isbn));
        if(libroEncontrado != null){
            System.out.println("===== LIBRO ENCONTRADO =====");
            System.out.println(libroEncontrado);
            System.out.println("============================");
        }
        else{
            System.out.println("Libro NO encontrado.");
        }
    }
    
    private Libro buscarPorCodigo(String isbn){
        Libro libroBuscado = mapaLibros.get(isbn);
        
        return libroBuscado;
    }
    
    public boolean registrarSocio(){
        Socio socio = crearSocio();
        if(socios.agregar(socio)){
            mapaSocios.put(socio.getDni(), socio);
            System.out.println(mapaSocios);
            return true;
        }
        
        return false;
    }
    
    private Socio crearSocio(){
        String nombre;
        String apellido;
        String dni;
        String email;
        
        do{
            System.out.println("INGRESE EL NOMBRE: ");
            nombre = entrada.nextLine().trim();
       
        }while(nombre.isBlank() || nombre.isEmpty());
        
        do{
            System.out.println("INGRESE EL APELLIDO: ");
            apellido = entrada.nextLine();
            
        }while(apellido.isBlank() || apellido.isEmpty());
        
        do{
            System.out.println("INGRESE EL DNI: ");
            dni = entrada.nextLine().trim();
            
        }while(dni.isBlank() || dni.isEmpty());
        
        do{
            System.out.println("INGRESE EL EMAIL: ");
            email = entrada.nextLine();          
            
        }while(email.isBlank());
        
        Socio socio = new Socio(nombre, apellido, dni, email);
        
        return socio;
    }
    
    public void listarSocios(){
        System.out.println("\n======= SOCIOS =======");
        socios.listar();
        System.out.println("======================\n");
    }
    
    public void guardarDatos(){
        libros.guardarDatos("libros.dat");
        socios.guardarDatos("socios.dat");
        prestamos.guardarDatos("prestamos.dat");
    }
    
    public boolean cargarDatos(){
        boolean existeLibros = libros.cargarDatos("libros.dat");
        boolean existeSocios = socios.cargarDatos("socios.dat");
        boolean existePrestamos = prestamos.cargarDatos("prestamos.dat");
        
        //reconstruyo los indices
        mapaLibros = new HashMap<>();
        for(Libro libro : libros.getLista()){
            mapaLibros.put(libro.getCodigo(), libro);
        }
        
        mapaSocios = new HashMap<>();
        for(Socio socio : socios.getLista()){
            mapaSocios.put(socio.getDni(), socio);
        }
        
        mapaPrestamos = new HashMap<>();
        for(Prestamo prestamo : prestamos.getLista()){
            mapaPrestamos.put(prestamo.getLibro(), prestamo);
        }
        
        if(existeLibros && existePrestamos && existeSocios){
            System.out.println("SE CARGARON LISTAS E INDICES.");
            return true;
        }
        System.out.println("HUBO UN ERROR EN LA CARGA");
        return false;
        
        
    }
    
    
    
    private Prestamo crearPrestamo(Libro libro, Socio socio){
        
        Prestamo prestamo = new Prestamo(libro, socio);
        
        return prestamo;
    }
    
    public boolean registrarPrestamo(){
        String dni;
        String isbn;
        do{
            System.out.println("Ingrese el DNI del socio: ");
            dni = entrada.nextLine().trim();
        }while(dni.isBlank());
        
        Socio socio = buscarPorDNI(dni);
        if(socio != null){
            do{
                System.out.println("Ingrese el codigo del libro: ");
                isbn = entrada.nextLine().trim();
            }
            while(isbn.isBlank());
            
            Libro libro = buscarPorCodigo(isbn);
            if(libro != null){
                
                
                if(libro.isDisponible()){
                    Prestamo prestamo = new Prestamo(libro,socio);
                    if(prestamos.agregar(prestamo)){
                        libro.setDisponible(false);
                        mapaPrestamos.put(libro, prestamo);
                        return true;
                    }
                }
                else{
                    System.out.println("\nEl libro no esta disponible\n");
                    return false;
                }
            }
            else{
                System.out.println("CODIGO INEXISTENTE");
            }
        }
        else{
            System.out.println("NO SE ENCONTRO EL DNI");
        }
        return false;
    }
    
    public void listarPrestamos(){
        System.out.println("\n======= PRESTAMOS =======");
        for(Prestamo p : prestamos.getLista()){
            if(p.isActivo()){
                System.out.println(p);
            }
        }
        System.out.println("\n");
    }
    
    private Socio buscarPorDNI(String dni){
        Socio socioEncontrado = mapaSocios.get(dni);
        
        return socioEncontrado;
    }
    
    public boolean registrarDevolucion(){
        String dni;
        String isbn;
        
        do{
            System.out.println("Ingrese el DNI del socio: ");
            dni = entrada.nextLine().trim();
        }while(dni.isBlank());
        
        Socio socio = buscarPorDNI(dni);
                
        do{
            System.out.println("Ingrese el codigo del libro: ");
            isbn = entrada.nextLine().trim();
        }while(isbn.isBlank());
        
        Libro libro = buscarPorCodigo(isbn);
        
        if(socio != null){
            if(libro != null){
                
                Prestamo prestamo = mapaPrestamos.remove(libro);
                
                if(prestamo != null){
                    prestamos.eliminar(prestamo);
                    libro.setDisponible(true);
                    mapaPrestamos.remove(libro);
                    System.out.println("Se elimino el Prestamo");
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public boolean exportar() {
        try(FileWriter escritor = new FileWriter(nombreArchivo)){
            escritor.write("=== REPORTE DE PRESTAMOS ACTIVOS ===\n");
            
            for(Prestamo p : prestamos.getLista()){
                escritor.write(p.toString());
                escritor.write("\n");
            }
            return true;
        }
        catch(IOException e){
            System.out.println("ERROR AL EXPORTAR: " + e.getMessage());
            return false;
        }
    }
    
}
