package aoc.y2026.day03;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

/** https://adventofcode.com/2026/day/3 */
public class Day03 implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day03());
    }

    @Override
    public Object part1(Input input) {
        char[][] grid = input.grid();
        int width = grid[0].length;
        int height = grid.length;

        int squares = 0;
        for (int x = 0; x < height; x++) {
            for (int y = 0; y < width; y++) {
                if (grid[x][y] == '#') {
                    //is a tree
                    System.out.println("X: " + x + ", Y: " + y + " has a tree");
                    for (int dist = 1; dist < Math.min(width - y, height - x); dist++) {
                        if (grid[x+dist][y] == '#'
                        && grid[x][y+dist] == '#'
                        && grid[x+dist][y+dist] == '#') {
                            System.out.println("[" + x + "][" + y + "] \n " + "[" + (x+dist) + "][" + y + "] \n " + "[" + x + "][" + (y+dist) + "] \n " + "[" + (x+dist) + "][" + (y+dist) + "] \n form a square");
                            squares++;
                        }
                    }

                }
            }
        }
        return squares;
    }

    @Override
    public Object part2(Input input) {
        //System.out.println(input.text());
        char[][] grid = input.grid();
        int width = grid[0].length;
        int height = grid.length;

        int squares = 0;

        for (int x = 0; x < height; x++) {
            for (int y = 0; y < width; y++) {
                if (grid[x][y] == '#') {
                    //strom [x][y] je lavy roh stvorca (najlavejsi, pri rovnom stvorci lavy horny)
                    //size = velkost ramu, teda nenatoceneho stvorca, do ktoreho je stvorec vpisany
                    //(nie dlzka strany - tie sa rovnaju len pri tilt = 0)
                    for (int size = 1; size < width; size++) {
                        //tilt = o kolko su rohy posunute po okrajoch ramu, 0 = rovny stvorec
                        //max size - 1, aby sa kazdy stvorec zapocital len raz (z jeho najlavejsieho rohu);
                        //pri tilt >= size by sme ten isty stvorec nasli znova z ineho rohu
                        for (int tilt = 0; tilt < size; tilt++) {
                            try {
                                //dolny roh: size - tilt riadkov dole, tilt stlpcov doprava
                                if (grid[x + size - tilt][y + tilt] == '#') {
                                    //horny roh: tilt riadkov hore, size - tilt stlpcov doprava
                                    if (grid[x - tilt][y + size - tilt] =='#') {
                                        //pravy roh: na pravom okraji ramu, size stlpcov doprava
                                        if (grid[x + size - (2*tilt)][y + size] == '#') {
                                            squares++;
                                        }
                                    }
                                }
                            } catch (Exception exception) {
                                //niektory roh je mimo mriezky - taky stvorec neexistuje
                            }
                        }
                    }
                }
            }
        }

        return squares;
    }
}