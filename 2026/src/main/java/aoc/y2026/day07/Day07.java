package aoc.y2026.day07;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

import java.util.*;
import java.util.stream.Collectors;

/** https://adventofcode.com/2026/day/7 */
public class Day07 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day07());
    }

    @Override
    public Object part1(Input input) {
        Map<String, Coord> coordMap = readInstructionsAndConstructMap(input);

        return coordMap.get("SHOVEL").getCoords();
    }

    @Override
    public Object part2(Input input) {
        Map<String, Coord> coordMap = readInstructionsAndConstructMap(input);

        //return coordMap.get("X").getCoords();
        return "";
    }

    private Map<String, Coord> readInstructionsAndConstructMap(Input input) {
        List<String> inputLines = new ArrayList<>(){};
        inputLines.addAll(input.lines());
        Map<String, Coord> map = new HashMap<>();
        readAllPositioned(map, inputLines);
        int diff = map.size();
        int mapSizePrev = map.size();
        //kym sa nieco zmeni v mape
        while (diff > 0) {
            resolvePositionedFrom(map, inputLines);
            resolveBetween(map, inputLines);
            diff = map.size() - mapSizePrev;
            mapSizePrev = map.size();
        }

        return map;
    }

    private void readAllPositioned(Map<String, Coord> map, List<String> input) {
        for (String line : input.stream().filter(instruction -> instruction.contains("at")).toList()) {
            String[] split = line.split(" ");
            String[] loc = split[3].split(",");
            Coord n = new Coord(split[0], loc[0], loc[1]);
            //n.log();
            map.put(n.name, n);
            //remove resolved line
            input.remove(line);
        }
    }

    private void resolvePositionedFrom(Map<String, Coord> map, List<String> input) {
        for (String line : input.stream().filter(instruction -> instruction.contains("from")).toList()) {
            String[] split = line.split(" ");
            String[] loc = split[2].split(",");
            Coord target = map.get(split[4]);
            if (target == null) {
                //logUnresolved(split[4]);
                continue;
            }
            int x = loc[0].charAt(0) == '+' ? plus(target.x, loc[0].substring(1)) : minus(target.x, loc[0].substring(1));
            int y = loc[1].charAt(0) == '+' ? plus(target.y, loc[1].substring(1)) : minus(target.y, loc[1].substring(1));
            Coord n = new Coord(split[0], "" + x, "" + y);
            //n.log();
            map.put(n.name, n);
            //remove resolved line
            input.remove(line);
        }
    }

    private void resolveBetween(Map<String, Coord> map, List<String> input) {
        for (String line : input.stream().filter(instruction -> instruction.contains("between")).toList()) {
            String[] split = line.split(" ");
            Coord first = map.get(split[3]);
            Coord second = map.get(split[5]);
            if (first == null) {
                //logUnresolved(split[3]);
                continue;
            }
            if (second == null) {
                //logUnresolved(split[5]);
                continue;
            }

            int distX = Math.abs(Integer.parseInt(first.x) - Integer.parseInt(second.x)) / 2;
            int distY = Math.abs(Integer.parseInt(first.y) - Integer.parseInt(second.y)) / 2;

            int finalX = Math.min(getInt(first.x), getInt(second.x)) + distX;
            int finalY = Math.min(getInt(first.y), getInt(second.y)) + distY;

            Coord n = new Coord(split[0], "" + finalX, "" + finalY);
            //n.log();
            map.put(n.name, n);
            //remove resolved line
            input.remove(line);
        }
    }

    private void logUnresolved(String name) {
        System.out.println(name + " este nebol resolvnuty");
    }

    private int plus(String p1, String p2) {
        return Integer.parseInt(p1) + Integer.parseInt(p2);
    }

    private int minus(String p1, String p2) {
        return Integer.parseInt(p1) - Integer.parseInt(p2);
    }

    private int getInt(String intStr){
        return Integer.parseInt(intStr);
    }

    private record Coord(String name, String x, String y){
        private String getCoords() {
            return x + "," + y;
        }

        public void log() {
            System.out.println(name + " resolved at " + getCoords());
        }
    }
}