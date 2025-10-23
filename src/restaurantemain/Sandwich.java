
package restaurantemain;

import java.util.ArrayList;


public class Sandwich extends Receta {
    

    public Sandwich(String name, ArrayList<String> ingredientes, ArrayList<String> pasosDePreparacion) {
        super(name, ingredientes, pasosDePreparacion);
    }

 
      @Override
        public boolean isVegetariano() {
         return true;    
        }

        

        @Override
        public String tipoDePreparacion() {
        return "Plancha";    
        }

    @Override
    public int tiempoDePreparacion() {
         int tiempo = 2;
        int vocales = 0;    
         for (int i = 0; i < getName().length(); i++) {
            char v = getName().charAt(i);
            if ("aeiouAEIOU".indexOf(v) != -1) {
                vocales++;
            }
        }
        return tiempo + vocales;   
    }
        
        
}
            

    


    

