package market;

import java.util.List;

public abstract class Suppliers{
    protected  String  nom;
    protected int quality;
    protected int coutUnit;

    public Suppliers( String nom,int quality,int coutUnit){
        this.nom=nom;
        this.quality=quality;
        this.coutUnit=coutUnit;

    }
    public String getNom(){
        return this.nom;
    }
    public int getQuality(){
        return this.quality;
    }
    public int getCoutUnit(){
        return this.coutUnit;
    }

    public abstract Order choseOrder(List<Order> l);

    public boolean canAccept(Order o){
        if ((this.quality>=o.getMinQuality()) && (this.coutUnit<o.getPaidCost())){
            return true;
        }
        return false;
    }

    public String toString(){
        return this.nom;
    }
}