
package restaurantemain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class RestauranteMain {

    public static void main(String[] args) {
        Restaurante restaurante = new Restaurante();

        
        ArrayList<String> ingredientesPizzaVeg = new ArrayList<>(Arrays.asList("queso", "tomate", "aceituna"));
        ArrayList<String> pasosPizzaVeg = new ArrayList<>(Arrays.asList("Preparar masa", "Agregar ingredientes"));
        Pizza pizzaVeg = new Pizza("Pizza Vegetariana", ingredientesPizzaVeg, pasosPizzaVeg);

        
        ArrayList<String> ingredientesPizzaCarne = new ArrayList<>(Arrays.asList("queso", "tomate", "carne de res"));
        ArrayList<String> pasosPizzaCarne = new ArrayList<>(Arrays.asList("Preparar masa", "Agregar ingredientes"));
        Pizza pizzaCarne = new Pizza("Pizza Carnivora", ingredientesPizzaCarne, pasosPizzaCarne);

       
        ArrayList<String> ingredientesSandwich = new ArrayList<>(Arrays.asList("pan", "queso", "lechuga"));
        ArrayList<String> pasosSandwich = new ArrayList<>(Arrays.asList("Tostar pan", "Agregar queso y lechuga"));
        Sandwich sandwich = new Sandwich("Sandwich Vegetariano", ingredientesSandwich, pasosSandwich);

        
        restaurante.crearReceta(pizzaVeg.getName(), pizzaVeg);
        restaurante.crearReceta(pizzaCarne.getName(), pizzaCarne);
        restaurante.crearReceta(sandwich.getName(), sandwich);

       
        System.out.println("Recetas disponibles en el restaurante:");
        for (String name : restaurante.mapaRecetasRestaurante.keySet()) {
            System.out.println(" - " + name);
        }

        
        String eleccion;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Elige una receta para añadir al menú (o escribe 'fin' para terminar): ");
            eleccion = sc.nextLine();
            if (!eleccion.equalsIgnoreCase("fin")) {
                restaurante.anadirRecetaAlMenu(eleccion);
            }
        } while (!eleccion.equalsIgnoreCase("fin"));

       
        System.out.println("\nMENÚ DEL DÍA:");
        for (IFastFood receta : restaurante.menu.getElementos()) {
            System.out.println(" - " + ((Receta)receta).getName());
        }

        
        double tiempoMedio = restaurante.tiempoMedio();
        System.out.println("Tiempo medio de preparación: " + tiempoMedio);

        double porcVeg = restaurante.porcentajeVegetariano();
        System.out.println("Porcentaje vegetariano: " + porcVeg + "%");
    }
}

