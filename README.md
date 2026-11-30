# aoc26

Kotlin solutions for [Advent of Code 2026](https://adventofcode.com/2026), based on the [Advent of Code Kotlin Template][template] from JetBrains.

## Getting started

Requires JDK 25 and `curl`. The Gradle wrapper is included.

1. Put your Advent of Code session cookie in `session_cookie.txt` in the repository root, in the form `session=...`. This file is ignored by Git; do not share it.
2. Run `./get_puzzle_input.sh 1` to download day 1's input and create a solution and an empty example input file. Omit the argument to use today's day of the month. Inputs are available only after the puzzle unlocks.
3. Paste the puzzle's example into `src/day01/day01_test.txt`, then replace the placeholder implementations and expected values in `src/day01/Day01.kt`.
4. Run `day01.Day01Kt` from your IDE with the repository root as the working directory.

```sh
./gradlew build
```

`src/day00/Day00.kt` is the reusable daily template; `src/Utils.kt` contains shared helpers. Puzzle inputs and example input files are ignored by Git.

[template]: https://github.com/kotlin-hands-on/advent-of-code-kotlin-template
