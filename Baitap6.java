package baitap6;
import java.util.Random;
import java.util.Scanner;

public class Baitap6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int random = rd.nextInt(100) + 1;
        int guess;

        while (true) {
            System.out.print("Nhap so doan: ");
            guess = sc.nextInt();

            if (guess == random) {
                System.out.println("Chuc mung!");
                break;
            } else if (guess < random) {
                System.out.println("Nho hon");
            } else {
                System.out.println("Lon hon");
            }
        }
    }
}

