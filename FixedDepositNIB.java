import java.util.Scanner;
/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FixedDepositNIB
{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    Boolean d = true;
    double fr = 0.005;
    while(d){
    
        System.out.println("Enter your Principal Amount(min. 1000): ");
        double Prin = input.nextDouble();
        
        if (Prin < 1000){
        System.out.println("Invalid Amount Entered! Try Again:\n");
        continue;
        }
        
        System.out.println("Enter Annual Interest rate (8-12): ");
        double a = input.nextDouble();
        if(a < 8 || a > 12){
        System.out.println("Invalid Interest Value Entered! Try Again:\n");
        continue;
        }
        
        System.out.println("Enter Amount of Years(max. 5): ");
        int year = input.nextInt();
        if(year > 5 || year < 1){
        System.out.println("Invalid Amount of Years Entered! Try Again:\n");
        continue;
        }
        
        double monthlyInterest = (a / 100) / 12;
        int months = year * 12;
        
        double A = Prin;
        int m = 1;
        while (m <= months){
        
            A = A * (1 + monthlyInterest);
            m++;
            
        }
        
        double fee = A * fr;
        double FinalAmt = A - fee;
        
        System.out.println("Fixed Deposit Details:\n");
        System.out.printf("Principal(P): Rs %.2f\n", Prin);
        System.out.printf("Annual Rate(R): %.2f%%\n", a);
        System.out.printf("Monthly Rate(M): %.6f%%\n", monthlyInterest);
        System.out.println("Year Duration(T): \n"+year);
        System.out.println("Months (t): \n"+months);
        System.out.printf("Maturity Amount(A): Rs%.2f\n", A);
        System.out.printf("Fee Rate(f): 0.5%%\n");
        System.out.printf("Fee amount(F): Rs %.2f\n", fee);
        System.out.printf("Final Amount: Rs %.2f\n", FinalAmt);
    
    System.out.println("Do You Want to Continue? (True/False)");
    String depo = input.next();
    
    d = depo.equalsIgnoreCase("true");
}
    
    }
}
