import java.nio.file.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Solution {
    public static void main(String[] args) throws Exception {
        long answer = Files.lines(Path.of("input.txt"))
            .filter(line -> !line.isBlank())
            .map(Long::parseLong)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
            .limit(3)
            .mapToLong(Map.Entry::getKey)
            .reduce(1L, (a, b) -> a * b);

        System.out.println(answer);
    }
}
