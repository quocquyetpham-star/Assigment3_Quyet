package Lec06;
import java.util.Scanner;
public class Sodem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double sum = 0;
        int count = 0;
        double number;
        do {
            System.out.print("Nhap so (0 de ket thuc): ");
            number = scanner.nextDouble();
            if (number != 0) {
                sum = sum + number;
                count++;
            }
        } while (number != 0);
        if (count == 0) {
            System.out.println("Chua co du lieu.");
        } else {
            double average = sum / count;
            System.out.println("Tong = " + sum);
            System.out.println("So luong = " + count);
            System.out.println("Trung binh = " + average);
        }
    }
}
