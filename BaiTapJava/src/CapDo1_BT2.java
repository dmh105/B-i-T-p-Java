import java.util.ArrayList;
import java.util.Scanner;

public class CapDo1_BT2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> array = new ArrayList<>();
        while (true) {
            System.out.print("Nhập vào số (khác số để dừng): ");
            String input = scanner.nextLine();
            if (input.matches("\\d+")) {
                int number = Integer.parseInt(input);
                array.add(number);
            } else {
                break;
            }
        }
        if (array.size() < 2) {
            System.out.println(Integer.MAX_VALUE);
        } else {
            SecondMax(array);
        }
    }

    public static void SecondMax(ArrayList<Integer> arrayList) {
        int max = 0;
        int max2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            if (max < arrayList.get(i)) {
                max = arrayList.get(i);
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) == max) {
                continue;
            } else {
                if (max2 < arrayList.get(i)) {
                    max2 = arrayList.get(i);
                }
            }
        }
        System.out.println(max2);
    }
}
