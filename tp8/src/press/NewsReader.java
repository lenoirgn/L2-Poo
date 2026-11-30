package press;
import press.news.*;

public class NewsReader{
    protected String name;
    protected int numberOfReceivedNews;
    public NewsReader(String name){
        this.name=name;
        this.numberOfReceivedNews=0;
    }
    public String getName(){
        return this.name;
    }
    public int getNumberOfReceivedNew(){
        return this.numberOfReceivedNews;
    }

    public String toString(){
        return this.name+"- Point :"+this.numberOfReceivedNews;
    }

    public void receive(News news){
        this.numberOfReceivedNews++;
        this.publish(news);
    }
    protected void publish(News news){
        System.out.println(this+"\t+ -> \t"+ news);
    }
}