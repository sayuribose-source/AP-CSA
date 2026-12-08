public class palindrome {
    



public static boolean isPalindrome(String in){
    if(in.length()<=1){
        return true;
    }

    if(!in.substring(0,1).equals(in.substring(in.length()-1))){
        return false;
    }
return isPalindrome(in.substring(1,in.length()-1));


// public static boolean isPalindrome(String str, int low, int high){
//     if(low >= high){
//         return true;
//     }
//     if(!str.substring(low, low+1).equals(str.substring(high, high + 1))){

//     }
// }

//     if(in.length()>1){
//         String start = in.substring(0,1);
//         String end = in.substring(in.length()-1);
//         if(start.equals(end)){
//             for(int i = 1; i <in.length()-1; i++){
//                 start = in[i];
//                 end = in.substring(in.length - i);
             }
      }
  }


