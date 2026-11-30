package restaurante;

import java.util.Scanner;

/**
 * Helper class that contains methods to calculate the price of different dishes.
 */
public class Comidas {
    private final Scanner teclado = new Scanner(System.in);

    /**
     * Calculates the price for the "Bandeja Paisa" dish.
     * The method asks the user whether they want an additional side (1 = yes, 2 = no).
     * If the user selects 1, an additional charge of 2500 (10% of the base price) is added.
     * Otherwise a 10% discount is applied to the base price.
     *
     * @return the final total price for the dish
     */
    public double paisa() {
        double basePrice = 25000.0;
        System.out.println("Desea la adicion (1 para sí / 2 para no):");
        int opcion = teclado.nextInt();
        double total;
        if (opcion == 1) {
            double adicion = 2500.0; // 10% of base price
            total = basePrice + adicion;
            System.out.println("Bandeja Paisa con adición");
            System.out.println("Adición: " + adicion);
            System.out.println("Total: " + total);
        } else {
            double descuento = basePrice * 0.10; // 10% discount
            total = basePrice - descuento;
            System.out.println("Bandeja Paisa sin adición");
            System.out.println("Descuento: " + descuento);
            System.out.println("Total: " + total);
        }
        return total;
    }

    /**
     * Calculates the price for the "Mondongo" dish.
     * The method asks the user whether they want an additional side (1 = sí, 2 = no).
     * If the user selects 1, an additional charge of 2000 is added (example value).
     * Otherwise a 5% discount is applied to the base price.
     *
     * @return the final total price for the dish
     */
    public double mondongo() {
        double basePrice = 20000.0; // example base price for Mondongo
        System.out.println("Desea la adicion (1 para sí / 2 para no):");
        int opcion = teclado.nextInt();
        double total;
        if (opcion == 1) {
            double adicion = 2000.0; // example additional charge
            total = basePrice + adicion;
            System.out.println("Mondongo con adición");
            System.out.println("Adición: " + adicion);
            System.out.println("Total: " + total);
        } else {
            double descuento = basePrice * 0.05; // 5% discount
            total = basePrice - descuento;
            System.out.println("Mondongo sin adición");
            System.out.println("Descuento: " + descuento);
            System.out.println("Total: " + total);
        }
        return total;
    }
}
