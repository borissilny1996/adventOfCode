<#
.SYNOPSIS
    Scaffolds Advent of Code days. Creates the year module too if it does not exist yet.
.EXAMPLE
    .\scripts\new-day.ps1 -Year 2026 -Day 3
.EXAMPLE
    .\scripts\new-day.ps1 -Year 2027 -Day (1..12)
#>
param(
    [Parameter(Mandatory = $true)][int]$Year,
    [Parameter(Mandatory = $true)][int[]]$Day
)
$ErrorActionPreference = 'Stop'
$root = Split-Path $PSScriptRoot -Parent
$utf8NoBom = New-Object System.Text.UTF8Encoding $false

function Write-NewFile([string]$Path, [string]$Content) {
    if (Test-Path $Path) {
        Write-Host "exists   $Path"
        return
    }
    New-Item -ItemType Directory -Force (Split-Path $Path) | Out-Null
    [IO.File]::WriteAllText($Path, $Content, $utf8NoBom)
    Write-Host "created  $Path"
}

# --- year module -------------------------------------------------------------
$yearDir = Join-Path $root $Year
Write-NewFile (Join-Path $yearDir 'pom.xml') @"
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>aoc</groupId>
        <artifactId>advent-of-code</artifactId>
        <version>1.0-SNAPSHOT</version>
    </parent>

    <artifactId>aoc-$Year</artifactId>

    <dependencies>
        <dependency>
            <groupId>aoc</groupId>
            <artifactId>common</artifactId>
        </dependency>
    </dependencies>
</project>
"@

$parentPom = Join-Path $root 'pom.xml'
$pomText = [IO.File]::ReadAllText($parentPom)
if ($pomText -notmatch "<module>$Year</module>") {
    $pomText = $pomText -replace '(\s*)</modules>', "`$1    <module>$Year</module>`$1</modules>"
    [IO.File]::WriteAllText($parentPom, $pomText, $utf8NoBom)
    Write-Host "added    module $Year to pom.xml"
}

# --- days --------------------------------------------------------------------
foreach ($d in $Day) {
    $dd = '{0:D2}' -f $d
    $pkg = "aoc.y$Year.day$dd"
    $pkgPath = "aoc\y$Year\day$dd"
    $mainDir = Join-Path $yearDir "src\main\java\$pkgPath"
    $testDir = Join-Path $yearDir "src\test\java\$pkgPath"

    Write-NewFile (Join-Path $mainDir "Day$dd.java") @"
package $pkg;

import aoc.common.Input;
import aoc.common.Runner;
import aoc.common.Solution;

/** https://adventofcode.com/$Year/day/$d */
public class Day$dd implements Solution {

    public static void main(String[] args) {
        Runner.run(new Day$dd());
    }

    @Override
    public Object part1(Input input) {
        return null;
    }

    @Override
    public Object part2(Input input) {
        return null;
    }
}
"@

    Write-NewFile (Join-Path $mainDir 'input.txt') ''

    Write-NewFile (Join-Path $testDir "Day${dd}Test.java") @"
package $pkg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.common.Input;
import org.junit.jupiter.api.Test;

class Day${dd}Test {

    private static final Input EXAMPLE = Input.of("""
            paste the example input here
            """);

    private final Day$dd day = new Day$dd();

    @Test
    void part1() {
        assertEquals("expected", String.valueOf(day.part1(EXAMPLE)));
    }

    @Test
    void part2() {
        assertEquals("expected", String.valueOf(day.part2(EXAMPLE)));
    }
}
"@
}
