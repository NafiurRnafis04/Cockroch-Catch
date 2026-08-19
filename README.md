# Cockroach Catcher

A small Java Swing game: click the roach before it scurries off. Now with a
multi-screen GUI (Start → Game → Game Over → Leaderboard) and a lightweight,
dependency-free "database" that stores player names and scores between runs.

## How to run

Requires a JDK (11+). No external libraries or internet access needed.

```bash
javac *.java
java Main
```

## Project layout

| File | Responsibility |
|---|---|
| `Main.java` | Entry point, starts the GUI on the Swing event thread. |
| `MainFrame.java` | Owns the window and switches screens with `CardLayout`. |
| `StartPanel.java` | Name entry + "Start" / "Leaderboard" buttons. |
| `GamePanel.java` | The actual 30-second catching gameplay + HUD. |
| `GameOverPanel.java` | Shown after a round: final score + next actions. |
| `LeaderboardPanel.java` | Reads and displays the top 10 scores. |
| `Cockroach.java` | The target: movement, circular hit detection, drawing. |
| `ScoreDatabase.java` | Persists `name,score,timestamp` rows to `scores.db`. |
| `UITheme.java` | Shared colors/fonts/button styling so screens match. |

## About the "database"

`ScoreDatabase` stores each score as one line of a plain text file
(`scores.db`, created next to the class files the first time you play) rather
than using a JDBC driver like SQLite. That keeps the whole project runnable
with just `javac`/`java` — no drivers to download or configure — which is
what "lightweight" usually means for a small desktop game like this.

If you later want a real SQL database (e.g. for a course requirement that
specifically asks for SQL), only `ScoreDatabase.java` needs to change: swap
the file reads/writes in `saveScore()` and `loadAll()` for JDBC calls
against SQLite/H2, and every other class keeps working unchanged since they
only depend on `ScoreDatabase`'s public methods.

## Gameplay notes

- Score increments on every successful click; the roach shrinks slightly and
  every 5 points the movement timer speeds up, so later points are harder to get.
- Hit detection is circular, matching the oval that's actually drawn (the
  original bounding-box check let you score near-miss clicks on the corners).
- Scores are saved automatically when the timer hits 0, tagged with
  whatever name was entered on the Start screen.
