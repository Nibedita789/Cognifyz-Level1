import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

public class Task4_PasswordGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter password length: ");
        int length = sc.nextInt();
        sc.nextLine();   // clears the leftover Enter key

        if (length <= 0) {
            System.out.println("Length must be greater than 0");
            return;
        }

        System.out.print("Include numbers? (yes/no): ");
        boolean useNumbers = sc.nextLine().equalsIgnoreCase("yes");

        System.out.print("Include lowercase letters? (yes/no): ");
        boolean useLower = sc.nextLine().equalsIgnoreCase("yes");

        System.out.print("Include uppercase letters? (yes/no): ");
        boolean useUpper = sc.nextLine().equalsIgnoreCase("yes");

        System.out.print("Include special characters? (yes/no): ");
        boolean useSpecial = sc.nextLine().equalsIgnoreCase("yes");

        // 0 = number, 1 = lowercase, 2 = uppercase, 3 = special
        ArrayList<Integer> types = new ArrayList<>();
        if (useNumbers) types.add(0);
        if (useLower)   types.add(1);
        if (useUpper)   types.add(2);
        if (useSpecial) types.add(3);

        if (types.isEmpty()) {
            System.out.println("Please choose at least one type");
            return;
        }

        String password = "";

        for (int i = 0; i < length; i++) {
            // first pick a type, then pick a character from that type's ASCII range
            int type = types.get(random.nextInt(types.size()));
            int ascii = 0;

            if (type == 0) {
                ascii = random.nextInt(10) + 48;   // 0-9
            } else if (type == 1) {
                ascii = random.nextInt(26) + 97;   // a-z
            } else if (type == 2) {
                ascii = random.nextInt(26) + 65;   // A-Z
            } else {
                ascii = random.nextInt(15) + 33;   // special: ! to /
            }

            password += (char) ascii;
        }

        System.out.println("Generated password: " + password);
        sc.close();
    }
}
