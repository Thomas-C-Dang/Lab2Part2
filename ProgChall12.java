import java.util.Scanner; //scanner class
/**
 * Takes in a city, gives results of the city's length of characters, 
 * its variants in upper/lower case, and the first letter of the city.
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 9/7/2025
 */
public class ProgChall12
{
    public static void main (String[] args){
        
        //local variables
        String answer;
        int answerLength;
        
        // asks for a city name
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a city: ");
        answer = keyboard.nextLine();
        answerLength = answer.length();
        
        // calculations and results
        System.out.println("The city entered has: " + answerLength + 
            "\nIn upper case: " + answer.toUpperCase() + 
            "\nIn lower case: " + answer.toLowerCase() + "\nFirst Character: "
            + answer.charAt(0));
    }
}