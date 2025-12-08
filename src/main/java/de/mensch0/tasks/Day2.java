package de.mensch0.tasks;

import de.mensch0.utils.InputFileSize;
import de.mensch0.utils.InputProvider;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* https://adventofcode.com/2025/day/2 */
public class Day2 {

    public long solvePart1(InputFileSize fileSize) {
        List<String> inputLines = List.of(InputProvider.getInputString(2, fileSize).trim().split(","));

        return inputLines.parallelStream().map(line ->
                        Arrays.stream(line.split("-"))
                                .map(Long::parseLong).toList())
                .map(range -> findRepeatedNumbersInRange(range.get(0), range.get(1)))
                .flatMapToLong(a -> a.stream().mapToLong(Long::longValue))
                .sum();
    }

    public long solvePart2(InputFileSize fileSize) {
        // Parse input exactly like Part 1
        List<String> inputLines = List.of(InputProvider.getInputString(2, fileSize).trim().split(","));

        return inputLines.parallelStream().map(line ->
                        Arrays.stream(line.split("-"))
                                .map(Long::parseLong).toList())
                .map(range -> findInvalidIdsPart2(range.get(0), range.get(1)))
                .flatMapToLong(a -> a.stream().mapToLong(Long::longValue))
                .sum();
    }

    public static List<Long> findInvalidIdsPart2(long startRange, long endRange) {
        List<Long> invalidNumbers = new ArrayList<>();
        for (long i = startRange; i <= endRange; i++) {
            if (isMadeOfRepeatingPattern(i)) {
                invalidNumbers.add(i);
            }
        }
        return invalidNumbers;
    }

    private static boolean isMadeOfRepeatingPattern(long number) {
        String s = String.valueOf(number);
        int len = s.length();

        for (int m = 1; m <= len / 2; m++) {
            if (len % m == 0) {
                String pattern = s.substring(0, m);
                if (s.equals(pattern.repeat(len / m))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List<Long> findRepeatedNumbersInRange(long startRange, long endRange) {
        List<Long> repeatedNumbers = new ArrayList<>();
        long i = startRange;

        while (true) {
            String iStr = String.valueOf(i);
            i++;
            if (iStr.length() % 2 != 0) {
                if (i > endRange) break;
                continue;
            }
            String firstHalfStr = iStr.substring(0, iStr.length() / 2);
            String secondHalfStr = iStr.substring(iStr.length() / 2);
            if (firstHalfStr.equals(secondHalfStr)) {
                repeatedNumbers.add(Long.parseLong(iStr));
            }
            if (i > endRange) {
                break;
            }
        }
        return repeatedNumbers;
    }
}