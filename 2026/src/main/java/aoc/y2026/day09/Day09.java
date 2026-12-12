package aoc.y2026.day09;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

import java.util.*;

import static aoc.y2026.day09.Day09.Position.*;

/** https://adventofcode.com/2026/day/9 */
public class Day09 implements Solution {

    private final char obstruction = '#';
    private final char damaged = '.';
    private static final char vertical = '|';
    private static final char horizontal = '-';
    private static final char bottomright = 'F';
    private static final char bottomleft = '7';
    private static final char topright = 'L';
    private static final char topleft = 'J';

    public static void main(String[] args) {
        Runner.run(new Day09());
    }

    @Override
    public Object part1(Input input) {
        char[][] map = input.grid();
        int rows = map.length;
        int cols = map[0].length;

        boolean changed = true;
        while (changed) {
            changed = false;
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    if (map[row][col] == damaged) {
                        changed |= resolvePosition(map, row, col);
                    }
                }
            }
        }

        //nothing new has been resolved, sum print times
        long total = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                total += (long) printTime(map[row][col]) * (1 + row + 1000L * col);
            }
        }
        return total;
    }

    private int printTime(char c) {
        return switch (c) {
            case vertical -> 2;
            case horizontal -> 3;
            case bottomright -> 5;
            case bottomleft -> 7;
            case topright -> 11;
            case topleft -> 13;
            default -> 0;
        };
    }

    private void printMap(char[][] map) {
        for (char[] row : map) {
            System.out.println(Arrays.toString(row));
        }
    }

    @Override
    public Object part2(Input input) {
        return null;
    }

    private boolean resolvePosition(char[][] map, int row, int col) {
        Neigh vlavo = new Neigh(LEFT, charAt(map, row, col-1));
        Neigh vpravo = new Neigh(RIGHT, charAt(map, row, col+1));
        Neigh hore = new Neigh(UP, charAt(map, row-1, col));
        Neigh dole = new Neigh(BOTTOM, charAt(map, row+1, col));

        List<Neigh> neighs = List.of(vlavo, vpravo, hore, dole);
        List<Neigh> connected = new ArrayList<>();
        List<Neigh> open = new ArrayList<>();
        for (Neigh neigh : neighs) {
            if (neigh.isConnected()) {
                connected.add(neigh);
            }
            if (!neigh.isBlocked()) {
                open.add(neigh);
            }
        }

        //two neighbours already lead here
        if (connected.size() == 2) {
            map[row][col] = connectPositions(connected.getFirst().position(), connected.getLast().position());
            return true;
        }
        //two of 4 ways are blocked, so only one shape is possible
        if (open.size() == 2) {
            map[row][col] = connectPositions(open.getFirst().position(), open.getLast().position());
            return true;
        }
        return false;
    }

    private Character charAt(char[][] map, int row, int col) {
        try {
            return map[row][col];
        } catch (Exception ex) {
            return null;
        }
    }

    public enum Position {
        LEFT,
        UP,
        RIGHT,
        BOTTOM
    }

    private static char connectPositions(Position pos1, Position pos2) {
        if (pos1 == LEFT) {
            if (pos2 == RIGHT) {
                return horizontal;
            }
            if (pos2 == UP) {
                return topleft;
            }
            if (pos2 == BOTTOM) {
                return bottomleft;
            }
        }
        if (pos1 == RIGHT) {
            if (pos2 == UP) {
                return topright;
            }
            if (pos2 == BOTTOM) {
                return bottomright;
            }
            if (pos2 == LEFT) {
                return horizontal;
            }
        }
        if (pos1 == UP) {
            if (pos2 == BOTTOM) {
                return vertical;
            }
            if (pos2 == LEFT) {
                return topleft;
            }
            if (pos2 == RIGHT) {
                return topright;
            }
        }
        if (pos1 == BOTTOM) {
            if (pos2 == LEFT) {
                return bottomleft;
            }
            if (pos2 == RIGHT) {
                return bottomright;
            }
            if (pos2 == UP) {
                return vertical;
            }
        }
        return '.';
    }

    private record Neigh(Position position, Character character) {
        private boolean isTrace() {
            return character != null && character != '.' && character != '#';
        }

        /** a trace that leads to this position */
        private boolean isConnected() {
            return isTrace() && isReachable();
        }

        /** edge, obstruction, or a trace that leads elsewhere */
        private boolean isBlocked() {
            return character == null || character == '#' || (isTrace() && !isReachable());
        }

        private boolean isReachable() {
            if (position == LEFT) {
                return character == bottomright || character == horizontal || character == topright;
            }
            if (position == RIGHT) {
                return character == bottomleft || character == horizontal || character == topleft;
            }
            if (position == BOTTOM) {
                return character == topright || character == vertical || character == topleft;
            }
            if (position == UP) {
                return character == bottomright || character == vertical || character == bottomleft;
            }
            return false;
        }
    }
}