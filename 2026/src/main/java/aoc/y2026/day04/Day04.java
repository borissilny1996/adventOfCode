package aoc.y2026.day04;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

/** https://adventofcode.com/2026/day/4 */
public class Day04 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day04());
    }

    @Override
    public Object part1(Input input) {
        int total = 0;
        for (String barcode : input.lines()) {
            total += shortestPatternLength(barcode);
        }
        return total;
    }

    @Override
    public Object part2(Input input) {
        return shortestPatternLength(String.join("", input.lines()));
    }

    /** Najkratšia dĺžka vzorčeka, ktorým sa dá opakovaním vyfarbiť celý kód. */
    private int shortestPatternLength(String barcode) {
        for (int length = 1; length < barcode.length(); length++) {
            if (fitsPattern(barcode, length)) {
                return length;
            }
        }
        return barcode.length(); // celý kód ako vzorček sedí vždy
    }

    /** Každá pozícia vo vzorčeku musí mať vo všetkých opakovaniach rovnakú farbu (? sedí na všetko). */
    private boolean fitsPattern(String barcode, int length) {
        for (int positionInPattern = 0; positionInPattern < length; positionInPattern++) {
            char color = '?';
            for (int i = positionInPattern; i < barcode.length(); i += length) {
                char colorAtI = barcode.charAt(i);
                if (colorAtI == '?') continue;
                if (color != '?' && color != colorAtI) return false;
                color = colorAtI;
            }
        }
        return true;
    }
}
