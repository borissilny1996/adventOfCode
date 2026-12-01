# CLAUDE.md

Advent of Code solutions in Java 26, built with Maven. The solutions are written by the user: do not write or change puzzle solutions (`part1`/`part2`) unless explicitly asked.

## Layout

- `pom.xml`: parent POM (Java release 26, JUnit 5) that lists all modules.
- `common/`: shared code. For now only infrastructure: `Solution` (interface), `Input` (reading/parsing input), `Runner` (runs a day, prints answers and timings). Do not add puzzle-solving helpers (grids, points, directions, algorithms) unless asked.
- `<year>/` (e.g. `2026/`): one Maven module per year, artifactId `aoc-<year>`, depends on `common`.
  - Solution: `src/main/java/aoc/y<year>/dayNN/DayNN.java`, implements `Solution`, with `main` calling `Runner.run(new DayNN())`.
  - Input: `input.txt` in the same package folder as `DayNN.java`. Maven copies `*.txt` from `src/main/java` as resources.
  - Test: `src/test/java/aoc/y<year>/dayNN/DayNNTest.java`, with the puzzle example as a text block.
- `scripts/`: `new-day.ps1` (scaffolding) and `run.ps1` (run one day).

Days are zero-padded (`day01`). Packages use `y2026` because a Java package can't start with a digit. Years from 2025 on have 12 days, 2015–2024 had 25.

## Conventions

- Create new days and years only with `scripts/new-day.ps1`. It creates the year module and adds it to the parent POM if needed, and never overwrites existing files.
- Never use `@Disabled` on tests. Tests of unsolved days fail on purpose, so a full `mvn test` fails until every day is solved; test single days instead.
- `input.txt` files are git-ignored (Advent of Code asks not to publish inputs, and the GitHub repo is public). Never commit them.

## Commands (PowerShell, JDK 26 on `JAVA_HOME`)

```powershell
.\scripts\run.ps1 -Year 2026 -Day 1
mvn -pl 2026 -am test -Dtest=Day01Test -Dsurefire.failIfNoSpecifiedTests=false
.\scripts\new-day.ps1 -Year 2015 -Day (1..25)
```

## Git

- Commit directly to `develop`. It is the default branch, and there is no `main`. No feature branches, no pull requests.
- Commits are the user's own: no `Co-Authored-By` trailer and no other mention of Claude in commit messages.
- Commit or push only when the user asks.
