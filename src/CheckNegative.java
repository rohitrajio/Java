//4. Check if a number is positive or negative
import java.util.Scanner;

public class CheckNegative {
    public static void main(String[] args) {
        System.out.println("Enter the number: ");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        if(number>0){
            System.out.println("Positive");
        }
        else {
            System.out.println("Negative");
        }
    }
}
