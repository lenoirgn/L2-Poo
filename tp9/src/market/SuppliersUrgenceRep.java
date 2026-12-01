public class SuppliersUrgenceRep extents SupplierUrgence{
    private double seuil;
    public SuppliersUrgenceRep( String nom,int quality,int countUnit,double seuil ){
        super(nom,quality,countUnit);
        this.seuil=seuil;
    }

    @Overide
    public boolean canAccept(Order o){
        if (super.canAccept(o) && abs(this.quality - o.getMinQuality())<=this.seuil){
            return true;
        }
        return false;
    }
}

