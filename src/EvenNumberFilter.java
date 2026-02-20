import java.util.List;
import java.util.stream.Collectors;

public class EvenNumberFilter {

    // Static method to filter even numbers using lambda and Streams API
    public static List<Integer> filterEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)   // Lambda expression
                .collect(Collectors.toList());
    }
}
