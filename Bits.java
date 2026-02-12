
import java.util.Scanner;

public class Bits {
    public static void main(String[] args) {
        // int number = 5; // Example number
        // int bitPosition = 2; // Example bit position to check
        // int mask = 1 << bitPosition; // Create a mask for the specified bit position

        // if ((number & mask) == 0) {
        //     System.out.println("bit was zero");
        // } else {
        //     System.out.println("bit was one");
        // }

        // OR OPERATION
         
        // int number = 5;
        // int bitPosition = 1;    
        // int mask = 1 << bitPosition; 

        // int NewNumber = number | mask; // Set the bit at the specified position to 1
        // System.out.println("New number after OR operation: " + NewNumber);


        // clearbit 


        // int number = 5; // Example number
        // int bitPosition = 2;
       
        // int bitmask = 1>> bitPosition; // Create a mask for the specified bit position
        // int notbitmask = ~(bitmask); 
        // int newNumber = number & notbitmask; // Clear the bit at the specified position
        // System.out.println("New number after clearing the bit: " + newNumber);



        // TOGGLE BIT

        // int number = 5; 
        // int bitPosition = 1; 
        // int mask = 1 << bitPosition; 
        // int newNumber = number ^ mask; 
        // System.out.println("New number after toggling the bit: " + newNumber);

        // SET BIT


        // int number = 5;
        // int bitPosition = 1; 
        // int mask = 1 << bitPosition; 
        // int newNumber = number | mask; 
        // System.out.println("New number after setting the bit: " + newNumber);


        // CHECK IF A BIT IS SET
        // int number = 5; 
        // int bitPosition = 2; 
        // int mask = 1 << bitPosition; 
        // if ((number & mask) != 0) {
        //     System.out.println("Bit is set (1)");
        // } else {
        //     System.out.println("Bit is not set (0)");
        // }

        // CHECK IF A BIT IS CLEAR

        // int number = 5; 
        // int bitPosition = 2; 

        // int mask = 1 << bitPosition; 
        // if ((number & mask) == 0) {
        //     System.out.println("Bit is clear (0)");
        // } else {
        //     System.out.println("Bit is set (1)");
        // }

        // update bit
        Scanner scanner = new Scanner(System.in);
        int operation = scanner.nextInt(); 
        int number = scanner.nextInt();
        int bitPosition = scanner.nextInt();
        int mask = 1 << bitPosition;

        if (operation == 1) { // Set bit
            int newNumber = number | mask;
            System.out.println("New number after setting the bit: " + newNumber);
        } else if (operation == 2) { // Clear bit
            int notMask = ~mask;
            int newNumber = number & notMask;
            System.out.println("New number after clearing the bit: " + newNumber);
        
        }
    }
}