package market;
import market.Order;
import market.Suppliers;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class Market{
    private List<Suppliers> Listesuppliers;
    private Map<Suppliers,Order> register;

    public Market(){
       this.Listesuppliers = new ArrayList<>();
       this.register = new HashMap<>();
    }


    public List<Suppliers> getListeSuppliers(){
        return this.Listesuppliers;
    }

    public Map<Suppliers, Order> getRegister() {
    return this.register;
}

    public void registerSupplier(Suppliers s){
        this.Listesuppliers.add(s);
    }

    public void proposeOrder(List<Order> liste){
        List<Suppliers> freeSuplier=this.freeSuppliers();
        for(Suppliers supplier: freeSuplier){
            Order order=supplier.choseOrder(liste); 
            if (order != null) {
                liste.remove(order);
                this.register.put(supplier,order);
            }  
            }
    }

    public double totalCurrentPaidCost(){
        double sum=0;
        for(Order o: this.register.values()){
            sum+=o.getPaidCost();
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


