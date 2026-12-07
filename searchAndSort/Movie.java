public class Movie{
   public static void main(String[] args) {
    Movie m1 = new Movie("Interstellar", "Sci-Fi", "97");
    Movie m2 = new Movie("Princess Diaries", "romcom", "90");
    Movie m3 = new Movie("Inception", "Sci-Fi", "91");
    Movie m4 = new Movie("Dhoom", "action", "94");
    Movie[] movies = {m1,m2,m3,m4};
   }

   public static void sortMovie(Movie[] arr){
    //Iterate through each index of the array
    Movie m;
    for(int i = 0; i < arr.length; i++){
            int min = arr[i].getRating();
            int mIndex = i;
            m=arr[i];
            //Searching for smallest remaing value
            for(int j = i+1; j <arr.length; j++){
                if(arr[j].getRating() < min){
                    min = arr[j].getRating();
                    mIndex = j;
                }
            }
            
            arr[mIndex] = arr[i];
            arr[i] = min;
            //smallest remaing value is min, located at mIndex
            
            
        
    //     //Locate the matching element for that index(min/max)
    //     //Swap
    //     }
    //     //********************
        out = "{ ";
        for(int i = 0; i < arr.length; i++){
            out += arr[i]+",";
        }
        out += " }";
        System.out.println(out);
        
    

    }
}
   }

    String name;
    String genre;
    int rating; //out of 100
   
    public Movie(String name, String genre, int rating){
        this.name = name;
        this.genre = genre;
        this.rating = rating;
    }

public String getName(){
    return name;
}
public String getGenre(){
    return genre;
}
public int getRating(){
    return rating;



   }
    

}