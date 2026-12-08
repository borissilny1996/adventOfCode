package aoc.y2026.day08;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

/** https://adventofcode.com/2026/day/8 */
public class Day08 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day08());
    }

    @Override
    public Object part1(Input input) {
        ParsedInput parsedInput = parseInput(input);
        return getSeedOfLength(parsedInput).substring(parsedInput.start-1, parsedInput.start + parsedInput.length-1);
    }

    @Override
    public Object part2(Input input) {
        ParsedInput parsedInput = parseInput(input);
        long offset = 100_000_000_000_000L;
        return password(parsedInput.seed, parsedInput.start - 1 + offset, parsedInput.length);
    }

    /** Heslo od pozície firstIndex (indexované od 0). */
    private String password(String seed, long firstIndex, int length) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            result.append(charAt(seed, firstIndex + i));
        }
        return result.toString();
    }

    /** Znak na pozícii p (od 0) v nekonečne generovanom reťazci. */
    private char charAt(String seed, long p) {
        long L = seed.length();
        while (p >= L) {
            long m = p - L;                     // koľko znakov za seedom sme
            long n = triangularIndex(m);        // v ktorom bloku sme
            long j = m - n * (n + 1) / 2;       // offset v bloku (0..n)
            p = 2 * n - j;                      // odkiaľ sa znak skopíroval
        }
        return seed.charAt((int) p);
    }

    /** Najväčšie n, pre ktoré platí n(n+1)/2 <= m. */
    private long triangularIndex(long m) {
        long n = (long) ((Math.sqrt(8.0 * m + 1) - 1) / 2);   // odhad
        while (n * (n + 1) / 2 > m) n--;                       // korekcia, keby double
        while ((n + 1) * (n + 2) / 2 <= m) n++;                //   vyšiel o 1 vedľa
        return n;
    }

    private StringBuilder getSeedOfLength(ParsedInput parsedInput) {
        StringBuilder seed = new StringBuilder();
        seed.append(parsedInput.seed);
        int n = 0;
        while (seed.length() < parsedInput.start + parsedInput.length + 1) {
            String old = seed.substring(0);
            String part = seed.substring(n, n + n + 1);
            seed.append(new StringBuilder(part).reverse());
            n++;
            //System.out.println("Step: " + (n) + " From: " + old + ", to: " + seed);
        }

        return seed;
    }

    private ParsedInput parseInput(Input input) {
        String seed = input.lines().get(0).replace("Seed: ", "");
        int start = Integer.parseInt(input.lines().get(1).replace("Password start: ", ""));
        int length = Integer.parseInt(input.lines().get(2).replace("Password length: ", ""));
        return new ParsedInput(seed, start, length);
    }

    private record ParsedInput(String seed, int start, int length) {}
}