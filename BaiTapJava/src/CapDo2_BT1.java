import java.util.Scanner;

public class CapDo2_BT1 {
    public static void main(String[] args) {
        System.out.print("Vui lòng điền thu nhập cá nhân: ");
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double soThue;
        while (a < 0) {
            System.out.print("Vui lòng điền lại thu nhập cá nhân: ");
            a = sc.nextDouble();
        }
        if (a > 0 && a < 5) {
            soThue = a * 0.05;
            System.out.println(soThue + " VNĐ");
        } else if (a >= 5 && a < 10) {
            soThue = a * 0.1;
            System.out.println(soThue + "VNĐ");
        } else if (a >= 10 && a < 18) {
            soThue = a * 0.15;
            System.out.println(soThue + "VNĐ");
        } else if (a >= 18 && a < 32) {
            soThue = a * 0.2;
            System.out.println(soThue + "VNĐ");
        } else if (a >= 32 && a < 52) {
            soThue = a * 0.25;
            System.out.println(soThue + "VNĐ");
        } else if (a >= 52 && a < 80) {
            soThue = a * 0.3;
            System.out.println(soThue + "VNĐ");
        } else if (a >= 80) {
            soThue = a * 0.35;
            System.out.println(soThue + "VNĐ");
        }
    }
}
