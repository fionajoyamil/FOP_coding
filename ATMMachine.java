import java.util.Scanner;
import java.text.DecimalFormat;
public class ATMMachine 
{
    public static void main(String[] args) 
    {
     Scanner input = new Scanner(System.in);
     DecimalFormat df = new DecimalFormat("#,##0.00");
     
     //variables
     double balance = 25000;
    
      System.out.println("Welcome to RKBank, may I know what transaction you want to do?");
      System.out.print("Enter [B] for Balance Inquiry, and [W] for withdrawal of funds: ");
      String atm = input.nextLine();
      
      switch (atm)
      {
          case "B":
              System.out.println("\nYou remaining balance is: " + df.format(balance)); 
              break;
        
          case "W":
              System.out.print("\nEnter how much funds you want to withdraw: ");
              double withdraw = input.nextDouble();
              
              if (withdraw<= 25000)
              {
                   System.out.println("\nYou have withdrawn " + df.format(withdraw));
                   System.out.println("Your remaining balance is " + df.format((balance - withdraw)));
              }
              else if (withdraw> 25000)
              {
                  System.out.println("You don't have enough funds!");
              }
              break;
          default: 
                 System.out.print("\nError!");
                 break;
      }
        
    
    }
}  
     
