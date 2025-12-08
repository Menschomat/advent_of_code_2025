package de.mensch0.tasks;

import de.mensch0.utils.InputFileSize;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Day2Test {

    Day2 day2 = new Day2();

    @Test
    void solvePart1() {
        assertEquals(1227775554L, day2.solvePart1(InputFileSize.SMALL));
        assertEquals(24157613387L, day2.solvePart1(InputFileSize.FULL));
    }

    @Test
    void solvePart2() {
        assertEquals(4174379265L, day2.solvePart2(InputFileSize.SMALL));
        assertEquals(33832678380L, day2.solvePart2(InputFileSize.FULL));
    }
}