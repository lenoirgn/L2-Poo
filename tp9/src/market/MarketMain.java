package market;
import market.Order;
import market.Suppliers;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class MarketMain{

    public static void main(String [] args){
        OrderGenerator orderGenerator = new OrderGenerator();
        Market market = new Market();
        Suppliers supplier1 = new SupplierUrgence("Supplier 1", 1, 2);
        Suppliers supplier2 = new SuppliersOther("Supplier 2", 5, 2);
        Suppliers supplier3 = new SuppliersUrgenceRep("Supplier 3", 5, 5,2);
        Suppliers supplier4 = new SuppliersOther("Supplier 4", 3, 2);
        Suppliers supplier5 = new SupplierUrgence("Supplier 5", 2, 3);
        Suppliers supplier6 = new SuppliersOther("Supplier 6", 4, 1);
        market.registerSupplier(supplier1);
        market.registerSupplier(supplier2);
        market.registerSupplier(supplier3);
        market.registerSupplier(supplier4);
        market.registerSupplier(supplier5);
        market.registerSupplier(supplier6);
        
        List<Order> orders = new ArrayList<>();
        for (int i=0; i<5; i++){
            orders.add(orderGenerator.generateRandomOrder());
        }
        market.proposeOrder(orders);
        System.out.println("Assigned Orders:");
        for (Map.Entry<Suppliers, Order> entry : market.getRegister().entrySet()){
            System.out.println("("+entry.getKey()+", "+entry.getValue()+")");  
        }
        System.out.println("Total Paid Cost: "+market.totalCurrentPaidCost());
        System.out.println("Free Suppliers:");
        for (Suppliers s : market.freeSuppliers()){
            System.out.println(s); 
        }


    }
}