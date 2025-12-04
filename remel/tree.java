
/**
 * Write a description of class rr here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class tree
{
   public static void main(String [] args){
       int[] numbers= {3,7,1,7,4,7,9,2,7,5}; 
       int count = 0;
       
       for (int i = 0; i<
       numbers.length; i++){
           if(numbers[i]==7){
               count++;
           }
       }
      System.out.println("the number 7 appears " + count + " times.");
     }  
}  