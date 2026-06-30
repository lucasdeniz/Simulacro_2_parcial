package simulacion2;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //Menu.mostrarMenu();
        Biblioteca biblioteca = new Biblioteca();
        int opcion;
        String isbn;
        
        do{
            Menu.mostrarMenu();
            opcion = entrada.nextInt();
            entrada.nextLine();
            
            switch(opcion){
                case 1 : biblioteca.registrarLibro(); break;
                case 2 : biblioteca.listarLibros(); break;
                case 3 : 
                    do{
                        System.out.println("INGRESE ISBN: ");
                        isbn = entrada.nextLine();
                    }while(isbn.isEmpty());
                    biblioteca.buscarLibroPorCodigo(isbn);
                    break;
                case 4 : biblioteca.registrarSocio();break;
                case 5 : biblioteca.listarSocios();break;
                case 6 : if(biblioteca.registrarPrestamo()){
                            System.out.println("Prestamo Registrado.");
                        }
                        else{
                            System.out.println("NO SE REGISTRO EL PRESTAMO");
                        }
                        break;
                case 7 : if(biblioteca.registrarDevolucion()){
                            System.out.println("Se elimino el prestamo.");
                        }
                        else{
                            System.out.println("No se pudo eliminar el prestamo");
                        }
                        break;
                case 8 : biblioteca.listarPrestamos();break;
                case 9 : if(biblioteca.exportar()){
                            System.out.println("Reporte de prestamos generado.");
                         }
                         else{
                            System.out.println("No se pudo exportar el archivo de prestamos.");
                         }
                         break;
                case 10 : biblioteca.guardarDatos(); break;
                case 11 : biblioteca.cargarDatos(); break;
                default : break;
            }
            
        }while(opcion != 0);
//un cambiaso para probar netbeans
    }
}
