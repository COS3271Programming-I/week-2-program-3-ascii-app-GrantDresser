import java.util.Random;

public class ASCIIApp {
    public static void main(String[] args) {

        Random rand = new Random();

        // Random number from 0 to 255
        int number = rand.nextInt(256);

        // Convert the values
        String binary = Integer.toBinaryString(number);
        String hex = Integer.toHexString(number);
        char asciiChar = (char) number;

        // Output 
        System.out.println("Decimal: " + number);
        System.out.println("Binary: " + binary);
        System.out.println("Hexadecimal: " + hex);
        System.out.println("ASCII Character: " + asciiChar);
    }
}