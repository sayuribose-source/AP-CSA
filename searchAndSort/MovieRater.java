import java.util.Scanner;

public class MovieRater {
    
    
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Movie Rater!");
    Movie m1 = new Movie("Interstellar", "Scientists going to space and travelling dimensions", 97);
    Movie m2 = new Movie("Princess Diaries", "girl finding out that shes a princess", 90);
    Movie m3 = new Movie("Inception", "Stealing dreams", 91);
    Movie m4 = new Movie("Dhoom", "cop chases robbers on motorcycles", 94);
    Movie[] movies = {m1,m2,m3,m4};

    sortMovie(movies);




    int choice = 0;
    while (choice != 5){
        System.out.println("\nWhat do you want to do?");
        System.out.println("1. Add a movie");
        System.out.println("2. View all movies");
        System.out.println("3. Sort movies by rating");
        System.out.println("4. Search through movies by title");
        System.out.println("5. Quit");

        choice = scanner.nextInt();
        scanner.nextLine();
        

        if (choice == 1){
    System.out.println("\nInput a movie title: ");
    String title = scanner.nextLine().trim();
    System.out.println("Add a movie description: ");
    String desc = scanner.nextLine().trim();
    System.out.println("What would you rate the movie(1-100)?");
    int rating = scanner.nextInt();
    scanner.nextLine();
    
    // rating = scanner.nextInt();
    // scanner.nextLine(); 

    Movie newMovie = new Movie(title, desc, rating);

    Movie[] updatedMovies = new Movie[movies.length + 1];
    for (int i = 0; i < movies.length; i++) {
        updatedMovies[i] = movies[i];
    }
    updatedMovies[updatedMovies.length - 1] = newMovie;
    movies = updatedMovies;

    System.out.println("\nAdded: " + newMovie);


        }else if(choice == 2){
        for(Movie temp: movies){
            System.out.println(temp.toString());
        }
        }else if (choice == 3){
            sortMovie(movies);
            for(Movie temp: movies){
            System.out.println(temp.toString());
            }
        }else if(choice == 4){
            System.out.println("\nInput title to search: ");
            String searchTitle = scanner.nextLine().trim();
            printMovie(movies, searchTitle);
        }else if(choice == 5){
            System.out.println("\nBye");
        }
        
    }

}



   public static void sortMovie(Movie[] arr){
        //Iterate through each index of the array
        Movie m;
        for(int i = 0; i < arr.length; i++){
                int mIndex = i;
                m=arr[i];
                //Searching for smallest remaing value
                for(int j = i+1; j <arr.length; j++){
                    if(arr[j].compareTo(m)<0){
                        // min = arr[j].getRating();
                        mIndex = j;
                        m = arr[j];
                    }
                }
                
                arr[mIndex] = arr[i];
                arr[i] = m;
                
        }
    }

    public static void printMovie(Movie [] arr, String title){
        for(int i = 0; i<arr.length; i++){
            if(arr[i].getName().equals(title)){
                System.out.println(title + " is about " + arr[i].getDesc() + " and has a rating of " + arr[i].getRating());
                return;
            }
        }
        System.out.println("Movie Not found");
    }
   
}