package Lec06;
import java.util.Random;
import java.util.Scanner;
public class Bai10_Doanso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int secret = random.nextInt(20) + 1;
        int guess;
        int count = 0;
        do {
            System.out.print("Nhap so ban doan (1-20): ");
            guess = scanner.nextInt();
            count++;
            if (guess < secret) {
                System.out.println("Hay doan lon hon!");
            } else if (guess > secret) {
                System.out.println("Hay doan nho hon!");
            } else {
                System.out.println("Chuc mung! Ban da doan dung.");
                System.out.println("So lan da thu: " + count);
            }
        } while (guess != secret);
    }
}
