package de.mensch0.tasks;

import de.mensch0.utils.InputFileSize;
import de.mensch0.utils.InputProvider;

import java.util.List;

/* https://adventofcode.com/2025/day/3 */
public class Day3 {

    public long solvePart1(InputFileSize fileSize) {
        return solve(fileSize, 2);
    }

    public long solvePart2(InputFileSize fileSize) {
        return solve(fileSize, 12);
    }

    private long solve(InputFileSize fileSize, int sequenceLength) {
        return InputProvider.getInputLines(3, fileSize).stream()
                .mapToLong(line -> calculateMaxSubsequence(line, sequenceLength))
                .sum();
    }

    private long calculateMaxSubsequence(String line, int targetLength) {
        if (line.length() < targetLength) return 0;

        StringBuilder builtNumber = new StringBuilder(targetLength);
        int currentStartIndex = 0;
        for (int i = 0; i < targetLength; i++) {
            int digitsStillNeeded = targetLength - 1 - i;
            int searchEndIndex = line.length() - digitsStillNeeded;

            char maxChar = '/';
            int maxCharIndex = -1;
            for (int k = currentStartIndex; k < searchEndIndex; k++) {
                char c = line.charAt(k);
                if (c > maxChar) {
                    maxChar = c;
                    maxCharIndex = k;
                    if (maxChar == '9') break;
                }
            }
            builtNumber.append(maxChar);
            currentStartIndex = maxCharIndex + 1;
        }
        return Long.parseLong(builtNumber.toString());
    }
}