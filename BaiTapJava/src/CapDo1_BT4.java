import java.util.Scanner;

public class CapDo1_BT4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        CountWord(a);
    }

    public static void CountWord(String b) {
        String c = b.trim();
        int count = 1;
        for (int i = 0; i < c.length(); i++) {
            if (c.charAt(i) == ' ' && c.charAt(i - 1) != ' ') {
                count++;
            }
        }
        System.out.println(count);
    }
}
