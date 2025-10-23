
package restaurantemain;

import java.util.*;

public class Restaurante {
    public HashMap<String, IFastFood> mapaRecetasRestaurante;
    public Menu menu;

   
    public Restaurante() {
        mapaRecetasRestaurante = new HashMap<>();
        menu = new Menu();
    }

    
    public void crearReceta(String name, IFastFood receta) {
        mapaRecetasRestaurante.put(name, receta);
    }

    
    public void anadirRecetaAlMenu(IFastFood receta) {
        menu.getElementos().add(receta);
    }

   
    public void anadirRecetaAlMenu(String name) {
        IFastFood receta = mapaRecetasRestaurante.get(name);
        if (receta != null) {
            anadirRecetaAlMenu(receta);
        } else {
            System.out.println("Receta no encontrada.");
        }
    }

    
    public void anadirRecetaAlMenu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Recetas disponibles:");
        for (String name : mapaRecetasRestaurante.keySet()) {
            System.out.println(" - " + name);
        }
        System.out.print("Elige nombre de la receta para añadir al menú: ");
        String eleccion = scanner.nextLine();
        anadirRecetaAlMenu(eleccion);
    }

    
    public double tiempoMedio() {
        ArrayList<IFastFood> elementos = menu.getElementos();
        if (elementos.isEmpty()) {
            return -1;
        }
        int suma = 0;
        for (IFastFood receta : elementos) {
            suma += receta.tiempoDePreparacion();
        }
        return (double) suma / elementos.size();
    }

    
    public double porcentajeVegetariano() {
        ArrayList<IFastFood> elementos = menu.getElementos();
        if (elementos.isEmpty()) {
            return 0.0;
        }
        int vegetarianos = 0;
        for (IFastFood receta : elementos) {
            if (receta.isVegetariano()) {
                vegetarianos++;
            }
        }
        return (double) vegetarianos * 100 / elementos.size();
    }
}
