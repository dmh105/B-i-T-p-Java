import java.util.Scanner;

public class CapDo1_BT1 {
    public static void main(String[] args) {
        System.out.println("Nhập chuỗi ký tự");
        Scanner scanner = new Scanner(System.in);
        String a = scanner.nextLine().toLowerCase();
        ReturnString(a);
    }

    public static void ReturnString(String InputString) {
        char[] ArrayChar = InputString.toCharArray();
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        int count = 0;
        for (char s : ArrayChar) {
            for (char v : vowels) {
                if (s == v) {
                    count++;
                }
            }
        }
        char[] RemoveVowels = new char[ArrayChar.length - count];
        int i = 0;
        for (char c : ArrayChar) {
            boolean isVowel = false;
            for (char v : vowels) {
                if (c == v) {
                    isVowel = true;
                    break;
                }
            }
            if (!isVowel) {
                RemoveVowels[i++] = c;
            }
        }
        System.out.println(new String(RemoveVowels));
    }
}

