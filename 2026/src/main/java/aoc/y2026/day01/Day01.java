package aoc.y2026.day01;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;
import aoc.common.TypeConversion;

import java.util.*;

/** https://adventofcode.com/2026/day/1 */
public class Day01 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day01());
    }

    @Override
    public Object part1(Input input) {
        Map<String, Integer> occurenceMap = getOccurenceMap(input);

        List<Map.Entry<String, Integer>> list = getOccurenceMapSorted(occurenceMap);
        int result = 1;
        int count = 0;
        for (Map.Entry<String, Integer> entry : list.reversed()) {
            result *= TypeConversion.stringToInt(entry.getKey());
            count++;
            if (count == 3) break;
        }
        return result;
    }

    @Override
    public Object part2(Input input) {
        Map<String, Integer> occurenceMap = getOccurenceMap(input);

        List<Map.Entry<String, Integer>> list = getOccurenceMapSorted(occurenceMap);
        int result = 1;
        int count = 0;
        for (Map.Entry<String, Integer> entry : list) {
            result *= TypeConversion.stringToInt(entry.getKey());
            count++;
            if (count == 3) break;
        }
        return result;
    }

    private Map<String, Integer> getOccurenceMap(Input input) {
        Map<String, Integer> occurenceMap = new HashMap<>();
        for (String line : input.lines()) {
            occurenceMap.put(line, occurenceMap.getOrDefault(line, 0) + 1);
        }
        return occurenceMap;
    }

    private List<Map.Entry<String, Integer>> getOccurenceMapSorted(Map<String, Integer> map) {
        List<Map.Entry<String, Integer>> list = new LinkedList<>(map.entrySet());
        list.sort(Map.Entry.comparingByValue());
        return list;
    }
}