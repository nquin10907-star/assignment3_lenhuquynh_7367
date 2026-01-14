package baitap5;
import java.util.Random;
import java.util.Scanner;

public class Baitap5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int random = rd.nextInt(10) + 1;
        int count = 0;
        int guess;

        do {
            System.out.print("Nhap so (1-10): ");
            guess = sc.nextInt();
            count++;
        } while (guess != random);

        System.out.println("Doan dung!");
        System.out.println("So lan doan: " + count);
    }
}

