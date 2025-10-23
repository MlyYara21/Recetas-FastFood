
package restaurantemain;
import java.util.ArrayList;

public class Menu {
    
  
    private ArrayList<IFastFood> elementos;

    public Menu() {
       elementos = new ArrayList<>();
    }

    public ArrayList<IFastFood> getElementos() {
        return elementos;
    }

    public void setElementos(ArrayList<IFastFood> elementos) {
        this.elementos = elementos;
    }

    
}  
    
    
    
    
    

