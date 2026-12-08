package market;
import java.util.List;

public class SupplierUrgence extends Suppliers{
    public SupplierUrgence( String nom,int quality,int coutUnit){
        super(nom,quality,coutUnit);
    }
    
    public  Order choseOrder(List<Order> l){
      for(Order o:l){
        if (this.canAccept(o)){
            return o;
        }
      }
      return null; 
    }

}