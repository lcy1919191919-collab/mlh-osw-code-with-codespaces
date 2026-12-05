# Campus Walk Mini

A tiny Java command-line app that finds the fastest route across an entirely fictional campus. The example uses Dijkstra's algorithm with nonnegative walking times. It needs no API key, account data, external library, or real map.

## Run in GitHub Codespaces

1. Once these files are in a GitHub repo, choose **Code → Codespaces → Create codespace on main**. The dev container supplies Java 21 and Java support for VS Code. Use a 2-core machine if available and check your included usage before starting.
2. In the Codespace terminal, run:

   ```sh
   java -version
   bash scripts/check.sh
   java -cp out CampusWalk library garden
   ```

   Expected check output includes `CampusWalk: 6 checks passed.` and `gate -> hall -> library (5 minutes)`.

3. To practice making a change, edit a connection in `src/CampusWalk.java`, predict the effect, and run the app again. For example, change the garden–library link from two to four minutes, then rerun the checks and the custom command.

## Run locally

With JDK 17 or newer, run `bash scripts/check.sh` on Linux/macOS (or Git Bash) or `./scripts/check.ps1` in PowerShell.

## MLH Open Source Week

[Code with Codespaces](https://www.mlh.com/events/global-hack-week-open-source-week-1e/challenges/01a217c0-7fe8-f968-4ae4-621bd35593f6) asks for a GitHub repository link and a screenshot of challenge completion. After running in a real Codespace, capture the Codespace terminal with the version, demo, and successful checks. If MLH expects the linked GitHub Skills course's completion screen, obtain that screen through its official exercise; this Java example is not a substitute for that course's automated checks. Shut down the Codespace when finished.
