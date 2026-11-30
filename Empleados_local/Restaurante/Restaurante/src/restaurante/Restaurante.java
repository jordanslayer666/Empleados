/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package restaurante;

/**
 *
 * @author jorda
 */
public class Restaurante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Comidas comidas = new Comidas();
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        while (true) {
            System.out.println("Seleccione una opción:");
            System.out.println("1. Bandeja Paisa");
            System.out.println("2. Mondongo");
            System.out.println("3. Salir");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    double totalPaisa = comidas.paisa();
                    System.out.println("Total a pagar: " + totalPaisa);
                    break;
                case 2:
                    double totalMondongo = comidas.mondongo();
                    System.out.println("Total a pagar: " + totalMondongo);
                    break;
                case 3:
                    System.out.println("Gracias por usar el programa.");
                    return;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
            }
        }
    }
    
}
