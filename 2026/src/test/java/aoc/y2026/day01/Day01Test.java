package aoc.y2026.day01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day01Test {

    private static final Input EXAMPLE = Input.of("""
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """);

    private final Day01 day = new Day01();

    @Test
    void part1() {
        assertEquals("186276", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("193050", String.valueOf(day.part2(EXAMPLE)));
    }
}