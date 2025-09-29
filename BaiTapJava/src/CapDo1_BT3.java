import java.util.Scanner;

public class CapDo1_BT3 {
    public static void main(String[] args) {
        System.out.println("Nhập số nguyên dương n");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n < 0) {
            System.out.println("Nhập lại số nguyên dương: ");
            n = sc.nextInt();
        }
        Sum(n);
    }

    public static void Sum(int a) {
        int s = 0;
        for (int i = 0; i <= a; i++) {
            if (i % 2 == 0) {
                s = s + i;
            }
        }
        System.out.println(s);
    }
}
