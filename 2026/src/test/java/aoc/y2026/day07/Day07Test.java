package aoc.y2026.day07;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day07Test {

    private static final Input EXAMPLE = Input.of("""
            paste the example input here
            """);

    private final Day07 day = new Day07();

    @Test
    void part1() {
        assertEquals("expected", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("expected", String.valueOf(day.part2(EXAMPLE)));
    }
}