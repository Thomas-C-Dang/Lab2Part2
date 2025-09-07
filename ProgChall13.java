import java.util.Scanner; // scanner class
/**
 * Write a description of class ProgChall13 here.
 *
 * @author Thomas Dang
 * @version v1.0
 */
public class ProgChall13
{
    public static void main (String[] args){
        // local variables
        final double taxRate = 0.0675;
        final double tipRate = 0.2;
        double initTotal, grandTotal, tax, tip;
        
        // asks user for total bill
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter meal amount: ");
        initTotal = keyboard.nextDouble();
        
        //computes the tax, tip, and grand total
        
        tax = initTotal * taxRate;
        tip = initTotal * tipRate;
        grandTotal = initTotal + tax + tip;
        
        System.out.printf("The tax is: $%,.2f\nThe tip is: $%,.2f\nThe meal cost with tax and tip is: $%,.2f", 
            tax, tip, grandTotal);
    }
}