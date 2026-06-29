
package simulacion2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Biblioteca {
    Scanner entrada = new Scanner(System.in);
    
    private Repositorio<Libro> libros;
    private Repositorio<Socio> socios;
    
    HashMap<String, Libro> mapaLibros;
    HashMap<String, Socio> mapaSocios;
    //private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        libros = new Repositorio<>();
        socios = new Repositorio<>();
        mapaLibros = new HashMap<>();
        mapaSocios = new HashMap<>();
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
            dni = entrada.nextLine();
            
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
    }
    
    public void cargarDatos(){
        libros.cargarDatos("libros.dat");
        socios.cargarDatos("socios.dat");
    }
    
}
