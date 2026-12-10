public class Movie implements Comparable<Movie>{


    String name;
    String desc;
    int rating; //out of 100
   

   


    public Movie(String name, String desc, int rating){
        this.name = name;
        this.desc = desc;
        this.rating = rating;
    }


    

public String getName(){
    return name;
}
public String getDesc(){
    return desc;
}
public int getRating(){
    return rating;
   }
   public int compareTo(Movie other){
    if(this.getRating() != other.getRating()){
        return this.getRating() - other.getRating();
    }else{
        return (this.getName()).compareTo(other.getName());
    }
    }
    public String toString(){
        return (name + " is about " + desc + " and with a rating of " + rating);
    }
}
