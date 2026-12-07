package aoc.y2026.day06;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

import java.util.*;

/** https://adventofcode.com/2026/day/6 */
public class Day06 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day06());
    }

    @Override
    public Object part1(Input input) {
        Map<String, List<String>> directionMap = getMap(input);

        int squareSize = (int) Math.sqrt(directionMap.size());

        //corner always has only two neighs
        Map<String, Set<String>> reachableSetsFromCorner = new HashMap<>();
        for (Map.Entry<String, List<String>> corner : directionMap.entrySet().stream().filter(entry -> entry.getValue().size() == 2).toList()) {
            reachableSetsFromCorner.put(corner.getKey(), reachableWithin(directionMap, corner.getKey(), squareSize - 1));
        }

        Set<String> intersectionSet = null;
        for (Set<String> set : reachableSetsFromCorner.values()) {
            if (intersectionSet == null) {
                intersectionSet = set;
            } else {
                intersectionSet.retainAll(set);
            }
        }

        return new ArrayList<>(intersectionSet).getFirst();
    }

    @Override
    public Object part2(Input input) {
        Position p1 = new Position("1", 47,30);
        Position p2 = new Position("2", 29,59);
        Position p3 = new Position("3", 56,35);

        return solvePart2(input, List.of(p1, p2, p3), "2026");
    }

    public String solvePart2(Input input, List<Position> positions, String target) {
        Map<String, List<String>> map = getMap(input);

        int squareSize = (int) Math.sqrt(map.size());

        Map<String, Map<String, Integer>> cornerDistanceMap = new HashMap<>();
        //corner always has only two neigh
        for (Map.Entry<String, List<String>> corner : map.entrySet().stream().filter(entry -> entry.getValue().size() == 2).toList()) {
            cornerDistanceMap.put(corner.getKey(), getDistance(map, corner.getKey()));
        }

        String cornerA = cornerDistanceMap.keySet().stream().toList().getFirst();
        //has distance from A squarSize - 1
        String cornerB = cornerDistanceMap.get(cornerA).entrySet().stream().filter(entrySet -> entrySet.getValue() == squareSize - 1
        && cornerDistanceMap.containsKey(entrySet.getKey())).toList().getFirst().getKey();

        Map<String, Integer> cornerADistMap = cornerDistanceMap.get(cornerA);
        Map<String, Integer> cornerBDistMap = cornerDistanceMap.get(cornerB);

        GridPos one = gridPos("1", cornerADistMap, cornerBDistMap, squareSize - 1);
        GridPos two = gridPos("2", cornerADistMap, cornerBDistMap, squareSize - 1);
        GridPos three = gridPos("3", cornerADistMap, cornerBDistMap, squareSize - 1);
        GridPos targetPos = gridPos(target, cornerADistMap, cornerBDistMap, squareSize - 1);

        return "withoutSolution";
    }

    private Map<String, Integer> getDistance(Map<String, List<String>> map, String start) {
        Map<String, Integer> distanceMap = new HashMap<>();
        Set<String> currentLevel = new HashSet<>();
        currentLevel.add(start);
        distanceMap.put(start, 0);
        int dist = 0;
        while (currentLevel.size() > 0) {
            dist += 1;
            Set<String> nextLevel = new HashSet<>();
            for (String point : currentLevel) {
                for (String neigh : map.get(point)) {
                    if (!distanceMap.containsKey(neigh)) {
                        distanceMap.put(neigh, dist);
                        nextLevel.add(neigh);
                    }
                }
            }
            currentLevel = nextLevel;
        }

        return distanceMap;
    }

    private Set<String> reachableWithin(Map<String, List<String>> map, String start, int steps) {
        Set<String> lastReached = Set.of(start);
        for (int i = 0; i < steps; i++) {
            Set<String> nextLevel = new HashSet<>();
            //add all neighs for the last reached points
            for (String point : lastReached) {
                nextLevel.addAll(map.get(point));
            }
            lastReached = nextLevel;
        }
        return lastReached;
    }

    private Map<String, List<String>> getMap(Input input) {
        Map<String, List<String>> directionMap = new HashMap<>();
        for (String[] lineSplit : input.lines().stream().map(line -> line.split("-")).toList()) {
            String light = lineSplit[0];
            List<String> neighs = new ArrayList<>(Arrays.stream(lineSplit[1].split(",")).toList());
            directionMap.computeIfAbsent(light, _ -> new ArrayList<>()).addAll(neighs);
            //and add also light to all neigh's map
            for (String neigh : neighs) {
                directionMap.computeIfAbsent(neigh, _ -> new ArrayList<>()).add(light);
            }
        }

        return directionMap;
    }

    private GridPos gridPos(String light, Map<String, Integer> distA, Map<String, Integer> distB, int n) {
        int distanceFromA = distA.get(light);
        int distanceFromB = distB.get(light);
        return new GridPos((distanceFromA + distanceFromB - n) / 2, (distanceFromA - distanceFromB + n) / 2 );
    }

    record Position(String pointName, int x, int y){}

    record GridPos(int r, int c) {}
}