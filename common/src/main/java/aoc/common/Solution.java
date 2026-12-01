package aoc.common;

/**
 * One Advent of Code day: two parts solved from the same input.
 * Return whatever type the answer has (int, long, String...); it is printed with toString().
 */
public interface Solution {

    Object part1(Input input);

    Object part2(Input input);
}
