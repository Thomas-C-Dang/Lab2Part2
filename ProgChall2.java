import java.util.Scanner; //scanner
/**
 * Takes the user's first, middle and last name. Then prints out the name and
 * their initials.
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 9/7/2025
 */
public class ProgChall2
{
    // instance variables - replace the example below with your own
    public static void main(String[] args){
        // variables
        String first, middle, last;
        String initials;
        char firstInit, middleInit, lastInit;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        first = keyboard.nextLine();
        System.out.print("Enter your middle name: ");
        middle = keyboard.nextLine();
        System.out.print("Enter your last name: ");
        last = keyboard.nextLine();
        
        //assign initial and form them.
        firstInit = first.charAt(0);
        middleInit = middle.charAt(0);
        lastInit = last.charAt(0);
        
        //print results
        
        System.out.println("My name is: " + first + " " + middle 
            + " " + last + "\nMyinitials are: " + firstInit + middleInit + lastInit);
        
        
        
    }
}