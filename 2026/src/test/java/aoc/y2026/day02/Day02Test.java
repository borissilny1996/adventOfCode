package aoc.y2026.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day02Test {

    private static final Input EXAMPLE = Input.of("""
            paste the example input here
            """);

    private final Day02 day = new Day02();

    @Test
    void part1() {
        assertEquals("expected", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("expected", String.valueOf(day.part2(EXAMPLE)));
    }
}