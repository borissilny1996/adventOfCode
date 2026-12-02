package aoc.y2026.day02;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** https://adventofcode.com/2026/day/2 */
public class Day02 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day02());
    }

    @Override
    public Object part1(Input input) {
      //R O Y G B V (repeating order)
      List<Character> pattern = List.of('r', 'o', 'y', 'g', 'b', 'v');
      int distance = 0;
      int currentIndex = 0;

      for (char newWaypoint : input.text().toCharArray()) {
        int newIndex = pattern.indexOf(newWaypoint);
        int traveledDistance = 0;
        if (currentIndex == newIndex) {
          traveledDistance = pattern.size();
        } else if (currentIndex < newIndex) {
          traveledDistance = newIndex - currentIndex;
        } else {
          traveledDistance = pattern.size() - currentIndex + newIndex;
        }
        //System.out.println("Moved by " + traveledDistance + " from " + pattern.get(currentIndex) + " to " + pattern.get(newIndex));
        distance += traveledDistance;
        currentIndex = newIndex;
      }
      return (Object) distance;
    }

    @Override
    public Object part2(Input input) {
      Map<String, Integer> programMap = new HashMap<>();
      for (String programPoint : input.text().split("")) {
        programMap.put(programPoint, programMap.getOrDefault(programPoint, 0) + 1);
      }

      StringBuilder newInputProgram = new StringBuilder();
      for (String waypoint : "rvbgyo".split("")) { //different pattern because we want always the farest point next
        if (programMap.containsKey(waypoint)) {
          for (int i = 0; i < programMap.get(waypoint); i++) {
            newInputProgram.append(waypoint);
          }
        }
      }

      Input newInput = Input.of(newInputProgram.toString());
      System.out.println("New program: " + newInput.text());
      return part1(newInput);
    }

}