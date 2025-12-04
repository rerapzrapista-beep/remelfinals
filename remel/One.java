
/**
 * Write a description of class remel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class One
{
   public static void mian(String [] args){
       Scanner input = new Scanner(System.in);
       int num =0;
       while(num<1 || num>100){
           System.out.print("Enter a number between 1 and 100: ");
           num = input.nextInt();
        }
        System.out.println("valid number entered: " + num);
    }
}