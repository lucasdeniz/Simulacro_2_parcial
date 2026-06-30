
package simulacion2;

import java.io.Serializable;

public class Socio extends Persona implements Serializable{
    private String email;

    public Socio(String nombre, String apellido, String dni, String email) {
        super(nombre, apellido, dni);
        this.email = email;
    }

    public String getDni() {
        return dni;
    }
    
    
}
