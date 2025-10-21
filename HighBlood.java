import java.util.Scanner; 
public class HighBlood 
{
    public static void main(String[] args) 
    { 
        Scanner input = new Scanner(System.in); 
     
        double systolic = 0.0;
        double diastolic= 0.0;
    
        System.out.print("Enter Systolic: ");
        systolic = input.nextDouble(); 
        System.out.print("Enter Diastolic: ");
        diastolic = input.nextDouble(); 
        
        if (systolic<120 && diastolic<80) {
            System.out.print("You have normal blood pressure");
        }
        else if ((systolic>=120 && systolic<=129) && (diastolic<80)) {
            System.out.print("You have elevated blood pressure");
        }
        else if ((systolic>=130 && systolic<=139) || (diastolic>=80 && diastolic<=89)) {
            System.out.print("You have Stage 1 Hypertension, high blood pressure");
        }
        else if (systolic>140 || diastolic>90)  {
              System.out.print("You have Stage 2 Hypertension, high blood pressure");
        }
       
    }
}
