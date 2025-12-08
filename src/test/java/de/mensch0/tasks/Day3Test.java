package de.mensch0.tasks;

import de.mensch0.utils.InputFileSize;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Day3Test {

    Day3 day3 = new Day3();

    @Test
    void solvePart1() {
        assertEquals(357, day3.solvePart1(InputFileSize.SMALL));
        assertEquals(16946, day3.solvePart1(InputFileSize.FULL));
    }

    @Test
    void solvePart2() {
        assertEquals(3121910778619L, day3.solvePart2(InputFileSize.SMALL));
        assertEquals(168627047606506L, day3.solvePart2(InputFileSize.FULL));
    }
}