package aoc.y2026.day06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

import java.util.List;

class Day06Test {

    private static final Input EXAMPLE = Input.of("""
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
            """);

    private final Day06 day = new Day06();

    @Test
    void part1() {
        assertEquals("6", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        Day06.Position p1 = new Day06.Position("1", 11,20);
        Day06.Position p2 = new Day06.Position("2", 10,22);
        Day06.Position p3 = new Day06.Position("3", 12,20);
        assertEquals("12,22", String.valueOf(day.solvePart2(EXAMPLE, List.of(p1, p2, p3), "7")));
    }
}