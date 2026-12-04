package aoc.y2026.day04;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day04Test {

    private static final Input EXAMPLE = Input.of("""
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
            """);

    private final Day04 day = new Day04();

    @Test
    void part1() {
        assertEquals("16", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("16", String.valueOf(day.part2(
                Input.of("""
                        rro??
                        ?g
                        ?g???
                        ??r?????
                        ??g?
                        ??
                        yy?v?o
                        ???v
                        b?g??
                        ?y??v?or
                        ????r?o
                        ??
                        ?????
                        ?r??v?r
                        """)
        )));
    }
}