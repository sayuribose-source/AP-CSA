
package Recursion;

import java.util.Scanner;
public class NumberGuesser {
    int high;
    int low;
    Scanner s;
    int guesses;
   

    public NumberGuesser(){
        s = new Scanner(System.in);
        System.out.println("Welcome to number guesser.");
        System.out.println("Add a low range number: ");
        low = s.nextInt();
        System.out.println("Add a high range number: ");
        high = s.nextInt();
        guesses = 0;

        System.out.println("Guessing between:" + low + " and " + high);
    }

 public int guess(int low, int high){
    if(low  > high ){
        System.out.println("Wait—no numbers are left! Did you change your number?");
        return(0);
    }

    int mid = (low + high)/2;
    System.out.println("I guess " + mid);
    guesses++;
    String input;
    do{

    
        System.out.println("Higher (h), Lower (l), Correct (c)");
        input = s.next();
    }while(!(input.equals("h") || input.equals("l") || input.equals("c")));

    if(input.equals("c")){
        System.out.println("Game is over in " + guesses + " guesses!");
        return (mid);
    }else if(input.equals("l")){
        System.out.println("Lower");
        return guess(low, mid);

    }else{
        System.out.println("Higher");
        return guess(mid, high);
    }


    
 }
            

           
        
    public static void main (String[] args) {
            NumberGuesser n = new NumberGuesser();
         //   NumberGuesser n2 = new NumberGuesser();
            n.guess(n.low, n.high);
    }
    
    
    




    // do{
    //     System.out.println("")
    // }
}
