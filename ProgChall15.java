import java.util.Scanner; //scanner class
/**
 * This program is supposed to calculate and display the total cost of shares,
 * including the multiplication of the commission rate
 *
 * @author Thomas Dang
 * @since 9/7/2025
 * @version v1.0
 */
public class ProgChall15
{
    // instance variables - replace the example below with your own
    public static void main (String[] args){
        //variables
        double pricePerShare, totalCostShares, commission, total;
        int numShares;
        final double COMM_RATE = 0.02; //commission rate for each stock trade
        
        //get input for number of shares and cost per share, using the scanner object
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is the price per share: ");
        pricePerShare = keyboard.nextDouble();
        System.out.print("How many shares purchased: ");
        numShares = keyboard.nextInt();
        
        // computations
        
        //total costs of shares
        totalCostShares = numShares * pricePerShare;
         //commissions
        commission = totalCostShares * COMM_RATE;
        //add everything up
        total = totalCostShares + commission;
        
        
        //print output
        System.out.printf("Total cost of shares are: $%,.2f\nCommission cost is: $%,.2f\nTotal Cost is:$%,.2f", totalCostShares, commission, total);
    }
}