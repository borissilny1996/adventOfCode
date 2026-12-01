# Advent of Code

Java 26 + Maven multi-module project. `JAVA_HOME` must point to a JDK 26 (Maven compiles with `--release 26`). One module per year, plus `common` for shared code.

```
adventOfCode/
├── pom.xml                      parent: Java version, JUnit, list of modules
├── common/                      shared code: Solution, Input, Runner
├── 2026/
│   └── src/
│       ├── main/java/aoc/y2026/day01/
│       │   ├── Day01.java       part1() + part2(), run with main()
│       │   └── input.txt        your puzzle input (git-ignored)
│       └── test/java/aoc/y2026/day01/
│           └── Day01Test.java   the puzzle's example as a unit test
└── scripts/
    ├── new-day.ps1              scaffold days (and new year modules)
    └── run.ps1                  run one day from the command line
```

## Daily workflow

1. Paste your input into `2026/src/main/java/aoc/y2026/dayNN/input.txt`.
2. Put the puzzle's example and expected answer into `DayNNTest`. Tests of unsolved days fail on purpose.
3. Write `part1` until the test passes, then run `DayNN.main` (green arrow in the IDE) for the real answer.
4. Same for `part2`.

## Commands

```powershell
.\scripts\run.ps1 -Year 2026 -Day 1          # run a day
mvn -pl 2026 -am test                        # all tests of a year
mvn -pl 2026 -am test -Dtest=Day01Test -Dsurefire.failIfNoSpecifiedTests=false
.\scripts\new-day.ps1 -Year 2027 -Day (1..12) # start a new year (creates module, registers it in pom.xml)
```

## Notes

- Inputs are git-ignored because Advent of Code asks people not to publish them.
- Anything you write twice goes into `common`.
