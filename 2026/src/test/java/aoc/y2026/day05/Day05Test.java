package aoc.y2026.day05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day05Test {

    private static final Input EXAMPLE = Input.of("""
            [9] [*9] [/2] [1->9] [oct] [bksp]
            """);

    private final Day05 day = new Day05();

    @Test
    void part1() {
        assertEquals("4268", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("35332647", String.valueOf(day.part2(EXAMPLE)));
    }

    @Test
    void oct() {
        assertEquals("173", day.oct("123"));
        assertEquals("255", day.oct("173"));
        assertEquals("8621", day.oct("8621"));
    }

    @Test
    void backspace() {
        assertEquals("2", day.backspace("26"));
        assertEquals("0", day.backspace("2"));
    }

    @Test
    void replaceAll() {
        assertEquals("808", day.replaceAll("101", "1", "8"));
        assertEquals("8", day.replaceAll("0", "0", "8"));
    }

    @Test
    void divide() {
        assertEquals("16", day.divide("118", "7"));
        assertEquals("2", day.divide("16", "7"));
        assertEquals("16", day.divide("16", "0"));
    }

    @Test
    void multiply() {
        assertEquals("0", day.multiply("0", "11"));
        assertEquals("1353", day.multiply("123", "11"));
        assertEquals("1353", day.multiply("1353", "8"));
    }

    @Test
    void append() {
        assertEquals("7", day.append("0", "7"));
        assertEquals("77", day.append("7", "7"));
    }
}