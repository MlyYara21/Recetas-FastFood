
package restaurantemain;

import java.util.ArrayList;
public class Pizza extends Receta {

    public Pizza(String name, ArrayList<String> ingredientes, ArrayList<String> pasosDePreparacion) {
        super(name, ingredientes, pasosDePreparacion);
    }

    @Override
    public int tiempoDePreparacion() {
        int tiempo = 2;
        int letras = 0;
        String nombre = getName();

        for (int i = 0; i < nombre.length(); i++) {
            if (Character.isLetter(nombre.charAt(i))) {
                letras++;
            }
        }
        return tiempo + letras;
    }

    @Override
    public boolean isVegetariano() {
        for (String ingrediente : getIngredientes()) {
            if (ingrediente.equalsIgnoreCase("carne de res")) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String tipoDePreparacion() {
        return "Horno";
    }
}
    
    

