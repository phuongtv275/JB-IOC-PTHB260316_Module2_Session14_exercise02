import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> validNumbers = new ArrayList<>();
        int invalidCount = 0;

        System.out.println("--- CHUYỂN ĐỔI CHUỖI SANG SỐ NGUYÊN ---");
        System.out.println("(Nhập các chuỗi của bạn. Gõ 'exit' để kết thúc nhập liệu)");

        while (true) {
            System.out.print("Nhập chuỗi: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                int number = Integer.parseInt(input);

                validNumbers.add(number);

            } catch (NumberFormatException e) {
                invalidCount++;
            }
        }

        System.out.println("\nSố chuỗi hợp lệ: " + validNumbers.size());
        System.out.println("Số chuỗi không hợp lệ: " + invalidCount);
        System.out.println("Danh sách số nguyên hợp lệ: " + validNumbers);

        scanner.close();
    }
}