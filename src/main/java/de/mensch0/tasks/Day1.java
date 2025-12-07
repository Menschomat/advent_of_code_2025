package de.mensch0.tasks;

import de.mensch0.utils.InputFileSize;
import de.mensch0.utils.InputProvider;

import java.util.List;

/* https://adventofcode.com/2025/day/1 */
public class Day1 {
    public int solvePart1(InputFileSize fileSize) {
        int counter = 0;
        int currentPos = 50;
        List<String> inputLines = InputProvider.getInputLines(1, fileSize);
        for (String line : inputLines) {
            char direction = line.charAt(0);
            int steps = Integer.parseInt(line.substring(1));
            if (direction == 'L') {
                currentPos -= steps;
            } else {
                currentPos += steps;
            }
            currentPos = Math.floorMod(currentPos, 100);
            if (currentPos == 0) {
                ++counter;
            }
        }
        return counter;
    }

    public int solvePart2(InputFileSize fileSize) {
        long currentPos = 50;
        int zeroCrossings = 0;
        List<String> inputLines = InputProvider.getInputLines(1, fileSize);

        for (String line : inputLines) {
            char direction = line.charAt(0);
            int steps = Integer.parseInt(line.substring(1));
            long prevPos = currentPos;

            if (direction == 'L') {
                currentPos -= steps;
                long prevCycle = Math.floorDiv(prevPos - 1, 100);
                long currentCycle = Math.floorDiv(currentPos - 1, 100);
                zeroCrossings += (int) (prevCycle - currentCycle);
            } else {
                currentPos += steps;
                long prevCycle = Math.floorDiv(prevPos, 100);
                long currentCycle = Math.floorDiv(currentPos, 100);
                zeroCrossings += (int) (currentCycle - prevCycle);
            }
        }
        return zeroCrossings;
    }
}
