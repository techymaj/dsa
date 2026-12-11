package data_structures;

import java.util.Random;
import java.util.Scanner;

public class Arrays {
    // not a dynamic data structure.
//    public static int[] intArray = {
//            20, 35, -15, 7, 55, 1, -22
//    };
    public static int[] intArray = randomInts(10);

    private static int[] randomInts(int number) {
        Random random = new Random();
        int[] numbers = new int[number];
        for (int i = 0; i < number; i++) {
            numbers[i] = random.nextInt(number);
        }
        return numbers;
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);

        for (int el : intArray) {
            System.out.println(el);
        }

        System.out.print("Enter an index: ");
        int index = scanner.nextInt();

        System.out.printf("The number at index %d is %d\n ", index, intArray[index]);
    }
}
