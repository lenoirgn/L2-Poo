package market;
import java.util.List;
public class SuppliersOther extends Suppliers{
    public SuppliersOther( String nom,int quality,int coutUnit){
        super(nom,quality,coutUnit);
    }
    
    @Override
    public Order choseOrder(List<Order> l) {
        Order bestOrder = null;
        double bestMargin = 0;

        for (Order o : l) {
            if (this.canAccept(o)) {
                double margin = o.getPaidCost()
                        - this.coutUnit * o.getQuantity();

                if (bestOrder == null || margin > bestMargin) {
                    bestOrder = o;
                    bestMargin = margin;
                }
            }
        }

        return bestOrder;
    }

}