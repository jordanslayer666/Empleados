/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package coca.cola;

import java.util.Scanner;

public class CocaCola {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear objeto Scanner para leer la entrada del usuario
        Scanner entrada = new Scanner(System.in);
        String nombre = "";
        int antiguedad = 0;
        int clave = 0;

        System.out.println("****************************");
        System.out.println("Bienvenidos al sistema de vacaciones de The Coca Cola Company");
        System.out.println("****************************");
        System.out.println();
        System.out.println();

        System.out.print("Digite el nombre del empleado: ");
        nombre = entrada.nextLine();

        System.out.print("Digite la antigüedad del empleado (años): ");
        antiguedad = entrada.nextInt();

        System.out.print("Digite la clave del empleado: ");
        clave = entrada.nextInt();

        // Verificar la clave (en este ejemplo, la clave válida es 1)
        if (clave == 1) {
            if (antiguedad == 1) {
                System.out.println("El trabajador " + nombre + " tiene derecho a 6 días vacacionales.");
            } else if (antiguedad >= 2 && antiguedad <= 6) {
                System.out.println("El trabajador " + nombre + " tiene derecho a 14 días vacacionales.");
            } else if (antiguedad >= 7) {
                System.out.println("El trabajador " + nombre + " tiene derecho a 20 días vacacionales.");
            } else {
                System.out.println("El trabajador aún no tiene derecho a vacaciones.");
            }
        } else {
            System.out.println("Clave incorrecta. No se pueden determinar los días de vacaciones.");
        }

        // Cerrar el scanner
        entrada.close();
    }
}
