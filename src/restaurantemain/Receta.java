

package restaurantemain;

import java.util.ArrayList;

public abstract class Receta implements IFastFood {

    String name;
    private ArrayList<String> ingredientes;
    private ArrayList<String> pasosPreparacion;

    public Receta(String name, ArrayList<String> ingredientes, ArrayList<String> pasosDePreparacion) {
        this.name = name;
        this.ingredientes = ingredientes;
        this.pasosPreparacion = pasosPreparacion;
    }

    public String getName() {
        return name;
    }


    public ArrayList<String> getIngredientes() {
        return ingredientes;
    }

   
    public ArrayList<String> getPasosPreparacion() {
        return pasosPreparacion;
    }

public abstract boolean isVegetariano();
public abstract int tiempoDePreparacion();
public abstract String tipoDePreparacion();
  
}
    
    
    
    
