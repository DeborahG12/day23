import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // 1️⃣ Normal list (even + odd numbers)
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        System.out.println("Original List: " + numbers);
        System.out.println("Even Numbers List: " +
                EvenNumberFilter.filterEvenNumbers(numbers));

        System.out.println();

        // 2️⃣ Empty list
        List<Integer> emptyList = new ArrayList<>();

        System.out.println("Original List: " + emptyList);
        System.out.println("Even Numbers List: " +
                EvenNumberFilter.filterEvenNumbers(emptyList));

        System.out.println();

        // 3️⃣ List with only odd numbers
        List<Integer> oddList = Arrays.asList(1, 3, 5, 7);

        System.out.println("Original List: " + oddList);
        System.out.println("Even Numbers List: " +
                EvenNumberFilter.filterEvenNumbers(oddList));
    }
}