import java.util.Scanner;

public class Task2_Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word or phrase: ");
        String text = sc.nextLine();

        // make all letters small, then remove everything except a-z and 0-9
        text = text.toLowerCase();
        text = text.replaceAll("[^a-z0-9]", "");

        // two fingers: one at the start, one at the end
        int left = 0;
        int right = text.length() - 1;
        boolean mismatch = false;

        // move the fingers toward the middle
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                mismatch = true;
                break;
            }
            left++;
            right--;
        }

        if (mismatch) {
            System.out.println("Not a palindrome");
        } else {
            System.out.println("Palindrome");
        }
    }
}
