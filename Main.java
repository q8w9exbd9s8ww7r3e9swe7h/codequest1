
import java.lang.Math;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            double x = 40075 + sc.nextInt() * 2 * Math.PI;
            System.out.println((int)(x * 10) / 10.0);
        }
        sc.close();
    }
}
