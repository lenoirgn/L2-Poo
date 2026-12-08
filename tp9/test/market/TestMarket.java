package market;
import market.*;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class TestMarket{
    
    
    @Test
    public void testRegisterSupplier(){
        Suppliers sup= new SuppliersOther("timo",1,2);
        Market market= new Market();
        int len1=market.getListeSuppliers().size();
        market.registerSupplier(sup);
        int len2=market.getListeSuppliers().size();
        assertEquals(len2,len1+1);
    }

    @Test
    public void testProposeOrder(){
        Market market= new Market();
        Suppliers timo=new SuppliersOther("timo",1,2);
        market.registerSupplier(timo);
        List<Order> liste = new ArrayList<>(List.of(
        new Order(1, 2, 3),
        new Order(2, 3, 4),
        new Order(3, 4, 5),
        new Order(4, 5, 6)));
        market.proposeOrder(liste);
        assertFalse(liste.contains(market.getRegister().get(timo)));
    }
    @Test
    public void testAllMethodes(){
        Market market= new Market();
        Suppliers timo=new SupplierUrgence("timo",5,2);
        Suppliers leon=new SuppliersOther("leon",5,2);
        market.registerSupplier(leon);
        market.registerSupplier(timo);
        List<Order> liste = new ArrayList<>(List.of(
        new Order(1, 5, 3),
        new Order(2, 5, 6)));
        market.proposeOrder(liste);
        assertFalse(liste.contains(market.getRegister().get(timo)));
        // testFreeSuppliers
        assertEquals(0,market.freeSuppliers().size());
        // testTotalCurrentPaidCost
        assertEquals(9,market.totalCurrentPaidCost());
        // testGetAssignedOrders
        assertEquals(2, market.getAssignedOrders().size());
        assertTrue(market.getAssignedOrders().containsKey(timo));
        assertTrue(market.getAssignedOrders().containsKey(leon));

    }
    

    
}