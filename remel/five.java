
/**
 * Write a description of class five here.
 
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class five
{
  public static void main(String [] args){
      Scanner input = new Scanner(System.in);
      System.out.print("Enter a number: ");
      int num = input.nextInt();
      
      boolean isPrime = true;
      
      if (num <=1){
          isPrime = false;
        }else{
            for (int i =2; i <=num/2; i++){
                if(num % i ==0){
                    isPrime = false;
                    break;
                }
            }
        }
      if(isPrime){
          System.out.println(num + " is a prime number.");
        }else{
            System.out.println(num + " is not a prime number.");
        }
    }
}