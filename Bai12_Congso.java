package Lec06;
import java.util.Random;
import java.util.Scanner;
public class Bai12_Congso {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int score = 0;
        int wrong = 0;

        while (wrong < 3) {

            // Tao so luong so hang tu 2 den 5
            int n = random.nextInt(4) + 2;

            int sum = 0;

            // Tao cac so hang
            for (int i = 1; i <= n; i++) {
                int number = random.nextInt(10) + 1;

                System.out.print(number);

                sum = sum + number;

                if (i < n) {
                    System.out.print(" + ");
                }
            }

            System.out.print(" = ");
            int answer = scanner.nextInt();

            if (answer == sum) {
                System.out.println("Dung!");
                score++;
            } else {
                System.out.println("Sai! Dap an dung la: " + sum);
                wrong++;
            }
            System.out.println();
        }
        System.out.println("Tro choi ket thuc!");
        System.out.println("Tong diem: " + score);
    }
}
