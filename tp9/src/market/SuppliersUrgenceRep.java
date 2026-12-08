package market;
import java.util.List;
import static java.lang.Math.abs;
public class SuppliersUrgenceRep extends SupplierUrgence{
    private double seuil;
    public SuppliersUrgenceRep(String nom,int quality,int coutUnit,double seuil ){
        super(nom,quality,coutUnit);
        this.seuil=seuil;
    }

    @Override
    public boolean canAccept(Order o){
        if (super.canAccept(o) && abs(this.quality - o.getMinQuality())<=this.seuil){
            return true;
        }
        return false;
    }
}

