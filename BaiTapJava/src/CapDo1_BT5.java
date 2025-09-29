import java.util.Scanner;

public class CapDo1_BT5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        PrintFirstLetter(a);
    }

    public static void PrintFirstLetter(String b) {
        String c = b.trim();
        System.out.println(c.toUpperCase().charAt(0));
        for (int i = 0; i < c.length(); i++) {
            if (c.charAt(i) == ' ' && c.charAt(i + 1) != ' ' && c.charAt(i - 1) != ' ') {
                System.out.println(c.toUpperCase().charAt(i + 1));
            }
        }
    }
}

