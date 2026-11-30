package press;
import press.date.*;
import press.news.*;

public class RecentSpecificNewsReader extends SpecificNewsReader{
    protected int dureValidite; 

    public RecentSpecificNewsReader(String name,String motCle,int dureValidite){
        super(name,motCle);
        this.dureValidite=dureValidite;

    }
    public int getDureValidite(){
        return this.dureValidite;
    }
    @Override
    public void  publish(News news){
        Date dateCreation=news.getDate();
        Date dateToday = Date.now();
        if(!dateCreation.isOlderThan(dateToday, dureValidite)){
            super.publish(news);

        }

    }

}