package aoc.y2026.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day02Test {

    private static final Input EXAMPLE = Input.of("""
            obbvb
            """);

    private final Day02 day = new Day02();

    @Test
    void part1() {
        assertEquals("16", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
      assertEquals("32", String.valueOf(day.part2(Input.of("rybryb"))));
      assertEquals("33", String.valueOf(day.part2(Input.of("vrvbvg"))));
      assertEquals("55", String.valueOf(day.part2(Input.of("groovyyoyo"))));
      assertEquals("103", String.valueOf(day.part2(Input.of("roygbvroygbvroygbv"))));
    }
}