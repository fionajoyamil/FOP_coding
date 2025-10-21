import java.util.Scanner; 
public class Arithmetic 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
       //variables
        int firstNum; 
        int secondNum;
        int thirdNum;
        
        System.out.print("Enter 1st number: ");
        firstNum = input.nextInt();
        
        System.out.print("Enter 2nd number: ");
        secondNum = input.nextInt();
         
        System.out.print("Enter 3rd number: ");
        thirdNum = input.nextInt();
        
        //computation
        int addition = firstNum + secondNum + thirdNum;
        int subtraction = firstNum - secondNum - thirdNum;
        int multiplication = firstNum * secondNum * thirdNum;

         System.out.println("Addition: " + addition);
         System.out.println("Subtraction: " + subtraction);
         System.out.println("Multiplication: " + multiplication);
    }
}
