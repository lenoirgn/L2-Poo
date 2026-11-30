package press;
import press.news.*;
public class SpecificNewsReader extends NewsReader{
    
    protected  String motCle;
    public SpecificNewsReader(String name,String motCle){
        super(name);
        this.motCle=motCle;
    }
    public String getKeyWord(){
        return this.motCle;
    }

    @Override
    public   void publish(News news){
        String titre=news.getTitle();
        String texte=news.getText();
        if (titre.contains(this.motCle)){
            titre=titre.replace(this.motCle, "_" + this.motCle.toUpperCase() + "_");
        }
        if (texte.contains(this.motCle)){
            texte=texte.replaceAll(texte, "_" + this.motCle.toUpperCase() + "_");
        }

         System.out.println(this+"\t+ -> \t"+ new News(titre,texte,news.getStatus(),news.getDate()));

    }




}