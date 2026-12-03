package aoc.y2026.day03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day03Test {

    private static final Input EXAMPLE = Input.of("""
            #...#
            .....
            .....
            .....
            #...#
            """);

    private final Day03 day = new Day03();

    @Test
    void part1() {
        assertEquals("1", String.valueOf(day.part1(EXAMPLE)));
        assertEquals("1", String.valueOf(day.part1(Input.of("""
           .#..#
           .....
           .....
           .#..#
           .....
           """))));

        assertEquals("2", String.valueOf(day.part1(Input.of("""
           #..#
           .##.
           .##.
           #..#
           """))));

        assertEquals("2", String.valueOf(day.part1(Input.of("""
           #...#
           .....
           ..#.#
           .....
           #.#.#
           """))));

        assertEquals("5", String.valueOf(day.part1(Input.of("""
           #.#.#
           .....
           #.#.#
           .....
           #.#.#
           """))));

        assertEquals("30", String.valueOf(day.part1(Input.of("""
           #####
           #####
           #####
           #####
           #####
           """))));
    }

    @Test
    void part2() {
        assertEquals("1", String.valueOf(day.part2(EXAMPLE)));
        assertEquals("1", String.valueOf(day.part2(Input.of("""
           .#...
           ....#
           .....
           #....
           ...#.
           """))));

        assertEquals("1", String.valueOf(day.part2(Input.of("""
                ..#..
                .....
                #...#
                .....
                ..#..
           """))));

        assertEquals("6", String.valueOf(day.part2(Input.of("""
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
           """))));

        assertEquals("6", String.valueOf(day.part2(Input.of("""
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
           """))));

        assertEquals("196", String.valueOf(day.part2(Input.of("""
                #######
                #######
                #######
                #######
                #######
                #######
                #######
           """))));
    }
}