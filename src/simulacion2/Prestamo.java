
package simulacion2;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Prestamo implements Serializable{
    private static int contadorId = 1;
    private String idPrestamo;
    private Libro libro;
    private Socio socio;
    private LocalDateTime fechaPrestamo;
    private LocalDateTime fechaDevolucion;
    private boolean activo;
    
    public Prestamo(Libro libro, Socio socio) {
        this.libro = libro;
        this.socio = socio;
        this.activo = true;
        this.idPrestamo = String.valueOf(contadorId++);
        
        this.fechaPrestamo = LocalDateTime.now();//el prestamo se genera con la fecha y hora del sistema
        this.fechaDevolucion = LocalDateTime.now().plusDays(10);//se genera con la fecha y hora actual + 10 dias
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public boolean isActivo() {
        return activo;
    }

    
    
    @Override
    public String toString() {
        return "idPrestamo: " + idPrestamo + ", Libro: " + libro + ", Socio: " + socio + ", fechaPrestamo: " + fechaPrestamo + ", fechaDevolucion " + fechaDevolucion + ", activo=" + activo;
    }
    
    
}
