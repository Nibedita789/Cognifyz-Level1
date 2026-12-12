import java.util.Scanner;

public class Task1_TempConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take the number from the user
        System.out.print("Enter temperature: ");
        double num = sc.nextDouble();

        // take the scale and make it a capital letter
        System.out.print("Enter unit (C or F): ");
        char scale = Character.toUpperCase(sc.next().charAt(0));

        // the letter is where the number starts
        if (scale == 'C') {
            double f = num * 1.8 + 32;
            System.out.println("Fahrenheit: " + f);
        }
        else if (scale == 'F') {
            double c = (num - 32) / 1.8;
            System.out.println("Celsius: " + c);
        }
        else {
            System.out.println("Invalid unit");
        }
    }
}
