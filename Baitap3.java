package baitap3;
import java.util.Random;

public class Baitap3 {
    public static void main(String[] args) {
        Random rd = new Random();
        int n = rd.nextInt(78) + 3; // 3–80
        System.out.println("So: " + n);

        if (n % 2 == 0) {
            System.out.println("La so chan");
        } else {
            System.out.println("La so le");
        }
    }
}

