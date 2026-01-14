package baitap2;
import java.util.Random;

public class Baitap2 {
    public static void main(String[] args) {
        Random rd = new Random();
        double n = 1.8 + rd.nextDouble() * (8.0 - 1.8);
        System.out.println("So thuc ngau nhien: " + n);
    }
}
