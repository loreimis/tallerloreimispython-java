
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ESTUDIANTES
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner lector = new Scanner(System.in);

        System.out.println("digite su nombre: ");
        String nombre = lector.nextLine();

        System.out.println("digite su apellido: ");
        String apellido = lector.nextLine();

        System.out.println("digite su edad: ");
        int edad = lector.nextInt();

        System.out.println("coloque su sexo (Masculino/Femenino): ");
        String sexo = lector.next();

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("Es menor de edad.");
        }
        
        if (sexo.equals("Masculino")) {
            System.out.println("Es un Hombre.");
        } else {
            System.out.println("Es una Mujer.");
        }
    }
    
}
