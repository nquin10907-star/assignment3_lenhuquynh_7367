package baitap4;
import java.util.Random;
import java.util.Scanner;

public class Baitap4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        double random = 1.0 + rd.nextDouble() * 99;
        System.out.print("Nhap so thuc: ");
        double input = sc.nextDouble();

        if (input > random) {
            System.out.println("Lon hon so ngau nhien");
        } else if (input < random) {
            System.out.println("Nho hon so ngau nhien");
        } else {
            System.out.println("Bang so ngau nhien");
        }

        System.out.println("So ngau nhien la: " + random);
    }
}

