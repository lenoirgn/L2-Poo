public class SupplierUrgence extends Suppliers{
    public SupplierUrgence( String nom,int quality,int countUnit){
        super(nom,quality,countUnit);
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