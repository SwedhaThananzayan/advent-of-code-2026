import java.nio.file.*;

public class Solution {
    private static final String COLORS = "roygbv";

    public static void main(String[] args) throws Exception {
        String program = Files.readString(Path.of("input.txt")).trim();

        System.out.println("Part 1: " + solvePart1(program));
        System.out.println("Part 2: " + solvePart2(program));
    }

    private static long solvePart1(String program) {
        int current = 0; // Starts at 'r'
        long totalDistance = 0;

        for (char c : program.toCharArray()) {
            int target = COLORS.indexOf(c);
            if (target == -1) continue;

            int step = (target - current + 6) % 6;
            if (step == 0) step = 6;

            totalDistance += step;
            current = target;
        }
        return totalDistance;
    }

    private static long solvePart2(String program) {
        int[] counts = new int[6];
        int validLength = 0;

        for (char c : program.toCharArray()) {
            int idx = COLORS.indexOf(c);
            if (idx != -1) {
                counts[idx]++;
                validLength++;
            }
        }

        int current = 0; // Starts at 'r'
        long totalDistance = 0;

        for (int i = 0; i < validLength; i++) {
            int bestStep = -1;
            int bestTarget = -1;

            for (int target = 0; target < 6; target++) {
                if (counts[target] > 0) {
                    int step = (target - current + 6) % 6;
                    if (step == 0) step = 6;

                    if (step > bestStep) {
                        bestStep = step;
                        bestTarget = target;
                    }
                }
            }

            totalDistance += bestStep;
            counts[bestTarget]--;
            current = bestTarget;
        }
        return totalDistance;
    }
}
