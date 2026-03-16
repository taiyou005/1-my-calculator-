import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 簡単計算機 ===");

        while (true) {
            System.out.print("\n数字1を入力: ");
            double num1 = scanner.nextDouble();

            System.out.print("演算子を入力 (+, -, *, /): ");
            String operator = scanner.next();

            System.out.print("数字2を入力: ");
            double num2 = scanner.nextDouble();

            double result = 0;
            boolean valid = true;

            if (operator.equals("+")) {
                result = num1 + num2;
            } else if (operator.equals("-")) {
                result = num1 - num2;
            } else if (operator.equals("*")) {
                result = num1 * num2;
            } else if (operator.equals("/")) {
                if (num2 == 0) {
                    System.out.println("エラー: 0で割ることはできません");
                    valid = false;
                } else {
                    result = num1 / num2;
                }
            } else {
                System.out.println("エラー: 無効な演算子です");
                valid = false;
            }

            if (valid) {
                System.out.println("結果: " + num1 + " " + operator + " " + num2 + " = " + result);
            }

            System.out.print("\n続けますか？ (yes/no): ");
            String answer = scanner.next();
            if (!answer.equals("yes")) {
                System.out.println("終了します。");
                break;
            }
        }

        scanner.close();
    }
}