import java.util.ArrayList;
import java.util.Scanner;

public class CapDo2_BT3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String a = scanner.nextLine();
        removeDuplicate(a);
    }

    public static void removeDuplicate(String a) {
        String str = a.trim();
        String newString = "";
        ArrayList<Character> arrayList = new ArrayList<>();
        for (char s : str.toCharArray()) {
            if (!arrayList.contains(s)) {
                arrayList.add(s);
                newString = newString + s;
            }
        }
        System.out.println(newString);
    }
}
