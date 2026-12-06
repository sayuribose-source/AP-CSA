
package Recursion;
//imports scanner
import java.util.Scanner;
public class NumberGuesser {
    int high;
    int low;
    Scanner s;
    int guesses;
   

    public NumberGuesser(){
        s = new Scanner(System.in);
        //prompts
        System.out.println("Welcome to number guesser.");
        System.out.println("Add a low range number: ");
        //setting low to what the user inputs
        low = s.nextInt();
        System.out.println("Add a high range number: ");
        //setting high to what the user inputs
        high = s.nextInt();
        guesses = 0;

        System.out.println("Guessing between:" + low + " and " + high);
    }
//making sure the user didn't make an error
 public int guess(int low, int high){
    if(low  > high ){
        System.out.println("Wait—no numbers are left! Did you change your number?");
        return(0);
    }
    //making a new integer which is the middle of the ranges
    int mid = (low + high)/2;
    System.out.println("I guess " + mid);
    guesses++;
    String input;
    do{

    //prompts
        System.out.println("Higher (h), Lower (l), Correct (c)");
        input = s.next();
        //if input is NOT any of the allowed inputs, it keeps asking for correct input
    }while(!(input.equals("h") || input.equals("l") || input.equals("c")));

        //what it does when it guessed correctly
    if(input.equals("c")){
        System.out.println("Game is over in " + guesses + " guesses!");
        return (mid);
        
        //if the number is lower, the range is low - mid
    }else if(input.equals("l")){
        System.out.println("Lower");
        return guess(low, mid);
//if number is higher, the range is mid - high
    }else{
        System.out.println("Higher");
        return guess(mid, high);
    }


    
 }
            

           
        //makes a new number guesser
    public static void main (String[] args) {
            NumberGuesser n = new NumberGuesser();
         //   NumberGuesser n2 = new NumberGuesser();

         //its the new number guesser i made called n and uses n's low and high. i can input numbers in there but then
         //the code would use this range instead of the user input's range.
            n.guess(n.low, n.high);
    }
