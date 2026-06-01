import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount = sc.nextDouble();

        if (amount > 5000)
            amount = amount * 0.8;
        else if (amount > 2000)
            amount = amount * 0.9;

        System.out.println(amount);
    }
}