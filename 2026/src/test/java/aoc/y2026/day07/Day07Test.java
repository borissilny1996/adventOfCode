package aoc.y2026.day07;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day07Test {

    private static final Input EXAMPLE = Input.of("""
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """);

    private final Day07 day = new Day07();

    @Test
    void part1() {
        assertEquals("10185,13797", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("expected", String.valueOf(day.part2(EXAMPLE)));
    }
}