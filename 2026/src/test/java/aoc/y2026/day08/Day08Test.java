package aoc.y2026.day08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day08Test {

    private static final Input EXAMPLE = Input.of("""
            Seed: abcde
            Password start: 60
            Password length: 8
            """);

    private final Day08 day = new Day08();

    @Test
    void part1() {
        assertEquals("dceacbed", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("edebcaac", String.valueOf(day.part2(EXAMPLE)));
    }
}