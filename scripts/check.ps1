$ErrorActionPreference = 'Stop'
Push-Location (Join-Path $PSScriptRoot '..')
try {
    New-Item -ItemType Directory -Path out -Force | Out-Null
    javac -encoding UTF-8 --release 17 -d out src/CampusWalk.java tests/CampusWalkTest.java
    if ($LASTEXITCODE) { throw 'Compilation failed.' }
    java -cp out CampusWalkTest
    if ($LASTEXITCODE) { throw 'Tests failed.' }
    $demo = java -cp out CampusWalk
    if ($LASTEXITCODE -or $demo -ne 'gate -> hall -> library (5 minutes)') { throw 'Demo failed.' }
    $demo
} finally { Pop-Location }
