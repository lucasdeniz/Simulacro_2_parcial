
package simulacion2;

import java.io.Serializable;

public abstract class Persona implements Serializable{
    protected String nombre;
    protected String apellido;
    protected String dni;

    public Persona(String nombre, String apellido, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    public String getDni() {
        return dni;
    }
    

    @Override
    public String toString() {
        return "NOMBRE: " + nombre + ", APELLIDO: " + apellido + ", DNI: " + dni;
    }
    
    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        
        if(o == null || getClass() != o.getClass()){
            return false;
        }
        
        Persona persona = (Persona) o;
        
        return this.getDni().equals(persona.getDni());
    }
    
    
}
