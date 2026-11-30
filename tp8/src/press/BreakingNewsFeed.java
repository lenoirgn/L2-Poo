package press;
import java.util.ArrayList;
import press.news.*;

public class BreakingNewsFeed extends NewsReader{
    private ArrayList<NewsReader> liste;

    public BreakingNewsFeed(String name){
        super(name);
        this.liste= new ArrayList<>();
    }

    public ArrayList<NewsReader> getListe(){
        return this.liste;
    }
    @Override
    public void receive(News news){
        
        
        if (news.getStatus().equals("BREAKING")){
            this.numberOfReceivedNews++;
            for (NewsReader r: this.liste){
                r.receive(news);
                
            }
        }
        
    }

    public void  addReader(NewsReader r){
        this.liste.add(r);
    }




}