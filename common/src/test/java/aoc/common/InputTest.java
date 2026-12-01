package aoc.common;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class InputTest {

    @Test
    void normalizesLineEndingsAndTrailingNewline() {
        Input input = Input.of("a\r\nb\r\n");
        assertEquals(List.of("a", "b"), input.lines());
    }

    @Test
    void splitsBlocksOnBlankLines() {
        Input input = Input.of("1\n2\n\n3\n");
        assertEquals(List.of(List.of("1", "2"), List.of("3")), input.blocks());
    }

    @Test
    void extractsNumbersIncludingNegatives() {
        Input input = Input.of("x=12, y=-7 -> 300");
        assertEquals(List.of(12, -7, 300), input.ints());
    }

    @Test
    void buildsGrid() {
        char[][] grid = Input.of("ab\ncd").grid();
        assertArrayEquals(new char[] {'c', 'd'}, grid[1]);
    }
}
