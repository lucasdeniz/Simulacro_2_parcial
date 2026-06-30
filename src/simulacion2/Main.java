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
                case 8 : biblioteca.listarPrestamos();break;
                case 10 : biblioteca.guardarDatos(); break;
                case 11 : biblioteca.cargarDatos(); break;
                default : break;
            }
            
        }while(opcion != 0);

    }
}
