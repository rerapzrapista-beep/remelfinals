
/**
 * Write a description of class Six here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Six
{
    public static void main(String [] args){
        int[] numbers = {5,10,15,20,25};
        int left = 0;
        int right = numbers.length - 1;
        
        while(left < right){
            int temp = numbers[left];
            numbers[left]= numbers[right];
            numbers[right] = temp;
            
            left++;
            right--;
        }
        System.out.print("Reversed array:");
        for(int num : numbers){
            System.out.print(num + " ");
        }
    }
}