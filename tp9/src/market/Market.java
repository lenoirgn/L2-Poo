package market;
import java.util.ArrayList;
import market.Order;

public class Market{
    private List<Suppliers> Listesuppliers;
    private Map<Supplier,Order> register;

    public Market(){
       this.suppliers = new ArrayList<>();
       this.register = new HashMap<>();
    }

    public void registerSupplier(Suppliers s){
        this.Listesuppliers.add(s);
    }

    public void proposeOrder(List<Order> liste){
        List<supplier> freeSuplier=this.freeSuppliers();
        for(Suppliers supplier: freeSuplier){
            Order order=supplier.choseOrder(liste); 
            if (order != null) {
                liste.remove(order);
                this.register.put(supplier,order);
            }  
            }
    }

    public double totalCurrentPaidCost(Suppliers supplier){
        double sum=0;
        if (this.register.containsKey(supplier)){
            for (Order o: this.register.get(supplier)){
                sum+=o.getPaidCost();
            }

        }
        return sum;
    }

    public List<Suppliers> freeSuppliers() {
        List<Suppliers> liste= new ArrayList<>();
        for (Suppliers s: this.Listesuppliers){
            if (! this.register.containsKey(s)){
                liste.add(s);
            }
        }
        return liste;
    }

    public Map<Suppliers,Order> getAssignedOrders() {
        return this.register;
    }

}


