<#
.SYNOPSIS
    Compiles a year module and runs one day against its input.txt.
.EXAMPLE
    .\scripts\run.ps1 -Year 2026 -Day 1
#>
param(
    [Parameter(Mandatory = $true)][int]$Year,
    [Parameter(Mandatory = $true)][int]$Day
)
$ErrorActionPreference = 'Stop'
$root = Split-Path $PSScriptRoot -Parent
$dd = '{0:D2}' -f $Day

mvn -q -f "$root\pom.xml" -pl $Year -am compile
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

java -cp "$root\common\target\classes;$root\$Year\target\classes" "aoc.y$Year.day$dd.Day$dd"
