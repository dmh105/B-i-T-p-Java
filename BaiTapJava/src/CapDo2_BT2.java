import java.util.Scanner;

public class CapDo2_BT2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String a = scanner.nextLine();
        palindrome(a);
    }

    public static boolean palindrome(String a) {
        String str = a.replaceAll("\\s+", "").toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                System.out.println("False");
                return false;
            }
        }
        System.out.println("True");
        return true;
    }
}
