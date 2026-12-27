package Part2;

import java.util.Scanner;

public class OnlyPositives {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Give a number: ");
            int number = scanner.nextInt();

            if (number > 0) {
                System.out.print((int) Math.pow(number, 2) + " ");
            } else if (number < 0) {
                System.out.print("Unsuitable number ");
            } else {
                break;
            }

        }
    }
}
