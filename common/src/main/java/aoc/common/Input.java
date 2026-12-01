package aoc.common;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Puzzle input with the usual parsing helpers. */
public final class Input {

    private static final Pattern NUMBER = Pattern.compile("-?\\d+");

    private final String text;

    private Input(String text) {
        // Normalize Windows line endings and drop the trailing newline AoC inputs end with.
        this.text = text.replace("\r\n", "\n").stripTrailing();
    }

    /** Input from a literal string, e.g. the example in a test. */
    public static Input of(String text) {
        return new Input(text);
    }

    /** Input from the {@code input.txt} that sits next to the given class (in its package folder). */
    public static Input forClass(Class<?> type) {
        try (InputStream in = type.getResourceAsStream("input.txt")) {
            if (in == null) {
                String folder = type.getPackageName().replace('.', '/');
                throw new IllegalStateException(
                        "No input found. Paste your puzzle input into src/main/java/" + folder + "/input.txt");
            }
            return new Input(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** The whole input as one string. */
    public String text() {
        return text;
    }

    /** One entry per line. */
    public List<String> lines() {
        return text.lines().toList();
    }

    /** Groups of lines separated by blank lines. */
    public List<List<String>> blocks() {
        return Arrays.stream(text.split("\n\\s*\n"))
                .map(block -> block.lines().toList())
                .toList();
    }

    /** The input as a 2D char array, indexed [row][column]. */
    public char[][] grid() {
        return lines().stream().map(String::toCharArray).toArray(char[][]::new);
    }

    /** Every integer in the input, in order (negative numbers included). */
    public List<Long> longs() {
        return longs(text);
    }

    /** Every integer in the given string, in order (negative numbers included). */
    public static List<Long> longs(String s) {
        Matcher m = NUMBER.matcher(s);
        return m.results().map(r -> Long.parseLong(r.group())).toList();
    }

    /** Every integer in the input as int. */
    public List<Integer> ints() {
        return longs().stream().map(Math::toIntExact).toList();
    }

    @Override
    public String toString() {
        return text;
    }
}
