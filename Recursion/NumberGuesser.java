
package Recursion;

import java.util.Scanner;
public class NumberGuesser {
    int high;
    int low;
    Scanner s;
    int guesses;
   

    public NumberGuesser(){
        s = new Scanner(System.in);
    }

    public void game(){
        do{
            System.out.println("Welcome to number guesser.");
            System.out.println("Add a low range number: ");
            low = s.nextInt();

            System.out.println("Add a high range number: ");
            high = s.nextInt();
        }

    }
    public static void main (String[] args) {
            NumberGuesser n = new NumberGuesser();
            n.guess(n.high,n.low);
    }
    
    
    




    do{
        System.out.println("")
    }
}
