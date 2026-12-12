package aoc.y2026.day09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day09Test {

    private static final Input EXAMPLE_S = Input.of("""
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
            """);

    private static final Input EXAMPLE = Input.of("""
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
            """);

    private final Day09 day = new Day09();

    @Test
    void part1() {
        assertEquals("290521", String.valueOf(day.part1(EXAMPLE_S)));
        assertEquals("1853455", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("expected", String.valueOf(day.part2(EXAMPLE)));
    }
}