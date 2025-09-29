import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CapDo3_BT2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> arrayList = new ArrayList<>();
        String a = scanner.nextLine();
        for (int i = 0; i < a.length(); i++) {
            for (int j = a.length() - 1; j >= 0; j--) {
                if (LongestPalindromic(a, i, j)) {
                    arrayList.add(j - i + 1);
                    break;
                }
            }
        }
        int max = Max(arrayList);
        int batdau = arrayList.indexOf(max);
        for (int i = batdau; i < max + batdau; i++) {
            System.out.print(a.charAt(i));
        }
    }

    public static boolean LongestPalindromic(String str, int x, int y) {
        String b = "";
        String c = "";
        for (int i = x; i < y + 1; i++) {
            b = b + str.charAt(i);
            c = str.charAt(i) + c;
        }
        if (b.equals(c)) {
            return true;
        } else return false;
    }

    public static int Max(ArrayList<Integer> array) {
        int a = 0;
        for (int i = 0; i < array.size(); i++) {
            if (a < array.get(i)) {
                a = array.get(i);
            }
        }
        return a;
    }
}

