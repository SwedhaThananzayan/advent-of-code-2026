import java.nio.file.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        String program = Files.readString(Path.of("input.txt")).trim();
        String colors = "roygbv";
        
        int current = 0; // Starts at 'r'
        long totalDistance = 0;

        for (char c : program.toCharArray()) {
            int target = colors.indexOf(c);
            if (target == -1) continue; // Skip any stray whitespace/newlines
            
            int step = (target - current + 6) % 6;
            if (step == 0) {
                step = 6;
            }
            
            totalDistance += step;
            current = target;
        }

        System.out.println(totalDistance);
    }
}
