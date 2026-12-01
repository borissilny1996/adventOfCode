package aoc.common;

/** Runs a day against its input.txt and prints both answers with timings. */
public final class Runner {

    private Runner() {
    }

    public static void run(Solution solution) {
        Input input = Input.forClass(solution.getClass());
        System.out.println("== " + solution.getClass().getName() + " ==");
        if (input.text().isEmpty()) {
            System.out.println("(input.txt is empty - paste your puzzle input into it)");
        }
        runPart("Part 1", () -> solution.part1(input));
        runPart("Part 2", () -> solution.part2(input));
    }

    private static void runPart(String name, java.util.function.Supplier<Object> part) {
        long start = System.nanoTime();
        Object answer = part.get();
        long micros = (System.nanoTime() - start) / 1_000;
        String time = micros < 10_000 ? micros + " us" : (micros / 1_000) + " ms";
        System.out.printf("%s: %s   (%s)%n", name, answer == null ? "not solved yet" : answer, time);
    }
}
