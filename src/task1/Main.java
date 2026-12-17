package task1;

import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        int[] numbers = new Random().ints(10, 1, 101).toArray();

        System.out.println("Array contents:");
        Arrays.stream(numbers).forEach(number -> System.out.print(number + " "));
        System.out.println();

        int max = Arrays.stream(numbers).max().getAsInt();
        int min = Arrays.stream(numbers).min().getAsInt();

        System.out.println("Largest element: " + max);
        System.out.println("Smallest element: " + min);
    }
}