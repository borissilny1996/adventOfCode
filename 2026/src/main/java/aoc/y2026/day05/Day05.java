package aoc.y2026.day05;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/** https://adventofcode.com/2026/day/5 */
public class Day05 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day05());
    }

    @Override
    public Object part1(Input input) {
        Set<String> computedValues = new HashSet<>();

        List<String> buttons = Stream.of(input.text().split(" "))
                .map(s -> s.replace("[", "").replace("]", ""))
                .toList();
        for (String button1 : buttons) {
            String value1 = pushButton(button1, "0");
            for (String button2 : buttons) {
                String value2 = pushButton(button2, value1);
                for (String button3 : buttons) {
                    String value3 = pushButton(button3, value2);
                    //System.out.println("Computed value after pressing: " + button1 + " then " + button2 + " then " + button3 + " is " + value3);
                    computedValues.add(value3);
                }
            }
        }
        return computedValues.stream().mapToInt(Integer::parseInt).sum();
    }

    @Override
    public Object part2(Input input) {
        Set<String> computedValues = new HashSet<>();
        computedValues.add("0");
        boolean added = true;

        List<String> buttons = Stream.of(input.text().split(" "))
                .map(s -> s.replace("[", "").replace("]", ""))
                .toList();

        while (added) {
            Set<String> cycleValues = new HashSet<>();
            for (String button : buttons) {
                for (String value : computedValues) {
                    cycleValues.add(pushButton(button, value));
                }
            }
            //checks whether in cycle at least one value has been added, if not, no new value can be computed
            added = computedValues.addAll(cycleValues);
        }
        return computedValues.stream().mapToInt(Integer::parseInt).sum();
    }

    private String pushButton(String button, String currentValue) {
        if (button.equals("bksp")) {
            return backspace(currentValue);
        }
        if (button.contains("->")) {
            String[] replace = button.split("->");
            return replaceAll(currentValue, replace[0], replace[1]);
        }
        if (button.contains("oct")) {
            return oct(currentValue);
        }
        if (button.contains("/")) {
            return divide(currentValue, button.substring(1));
        }
        if (button.contains("*")) {
            return multiply(currentValue, button.substring(1));
        } else {
            return append(currentValue, button);
        }
    }

    protected String append(String value, String appender) {
        if (value.equals("0")) {
            return appender;
        }
        return value.length() == 4 ? value : value + appender;
    }

    protected String multiply(String value, String multiplicator) {
        String result = "" + (Integer.parseInt(value) * Integer.parseInt(multiplicator));
        return result.length() < 5 ? result : value;
    }

    protected String divide(String value, String divider) {
        if (divider.equals("0")) {
            return value;
        }
        return "" + (Integer.parseInt(value) / Integer.parseInt(divider));
    }

    protected String replaceAll(String input, String a, String b) {
        //normalize result so that 17 with 1 -> 0 ends like 7 and not 07
        return String.valueOf(Integer.parseInt(input.replaceAll(a, b)));
    }

    protected String oct(String value) {
        String octResult = Integer.toOctalString(Integer.parseInt(value));
        return octResult.length() < 5 ? octResult : value;
    }

    protected String backspace(String value) {
        if (value.length() == 1) {
            return "0";
        } else {
            return value.substring(0, value.length() - 1);
        }
    }
}