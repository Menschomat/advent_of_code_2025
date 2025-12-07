package de.mensch0.tasks;

import de.mensch0.utils.InputFileSize;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Day1Test {

    Day1 day1 = new Day1();

    @Test
    void solvePart1() {
        assertEquals(3, day1.solvePart1(InputFileSize.SMALL));
        assertEquals(1132, day1.solvePart1(InputFileSize.FULL));
    }
    @Test
    void solvePart2() {
        assertEquals(6, day1.solvePart2(InputFileSize.SMALL));
        assertEquals(6623, day1.solvePart2(InputFileSize.FULL));
    }
}