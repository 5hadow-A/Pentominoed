# PENTOMINOED

#### *-Built just like it was in 1984, except the factory accidentally welded a 5th block onto every piece causing 25% geometric inflation. You gotta survive 8 awkward pentominoes falling directly into your terminal, complete with modern movement assists so you don't immediately perish.*

## This is the Gameplay Demonstration

![Pentominoed demonstration](assets/gameplay.gif)

### Hope you enjoyed the gameplay XD.

---

# CONTROLS

| Key | Action |
|:---:|---|
| `A` | Move Left |
| `D` | Move Right |
| `S` | Soft Drop |
| `W` | Hard Drop |
| `O` | Rotate Left |
| `P` | Rotate Right |
| `L` | Mirror |

### HOW TO PLAY

- Use `A` and `D` to position your falling piece.
- Use `O` and `P` to rotate it.
- Press `L` to mirror it across the vertical axis.
- Hold `S` for a soft drop.
- Press `W` for a hard drop.
- Complete horizontal lines to clear them and score points.

*Sorry :( The controls are hardcoded in Version 001.  
Remappable controls are planned for a future version ☺!*

---

# SCORING SYSTEM

| Action                          |         Points          |
|:--------------------------------|:-----------------------:|
| Clearing 1 line                 |          +100           |
| Clearing 2 lines simultaneously |          +200           |
| Clearing 3 lines simultaneously |          +300           |
| Clearing 4 lines simultaneously |          +400           |
| Clearing 5 lines simultaneously |          +500           |
| Soft Drop                       |       +1 per row        |
| Hard Drop                       |       +2 per row        |
| Consecutive Line Clears         | +50 x (Combo Count - 1) |

> [!NOTE]
> **Game Over:** Filling the board to the top ends the game.

---

## DOWNLOAD PENTOMINOED

Want to play without compiling the source?

[Download the latest release](https://github.com/5hadow-A/Pentominoed/releases/latest)

---

# QUICK LAUNCH!

### **REQUIREMENTS**

- JDK 22 or higher.
- JLine 3.30.6 (included in the repository).

Don't have a JDK installed? No worries.

Get one here: [Eclipse Temurin JDK Downloads](https://adoptium.net/temurin/releases/)

Make sure you download a **JDK**, not just a JRE.

> **Fullscreen Note:** Pentominoed attempts to enter fullscreen automatically. If it doesn't switch to fullscreen on startup, you can do it manually:
> - **Windows:** Press `F11` (Windows Terminal) or `Alt + Enter` (some console hosts).
> - **macOS:** Press `Control + Command + F`.
> - **Linux:** Press `F11` (supported by many terminal emulators).
>
> Note: Fullscreen shortcuts may vary depending on your terminal application.

### Windows

**1. Clone the repository**

```cmd
git clone https://github.com/5hadow-A/Pentominoed.git
```

**2. Enter the directory**

```cmd
cd Pentominoed
```

**3. Compile the files and _RUN_ it simultaneously**

```cmd
if not exist out mkdir out & dir /s /b src\PENTOMINO_V001\*.java > sources.txt

javac -cp "lib/*" -d out @sources.txt

java --enable-native-access=ALL-UNNAMED -cp "out;lib/*" PENTOMINO_V001.HomeScreen
```

---

### Linux / MacOS

**1. Clone the repository**

```bash
git clone https://github.com/5hadow-A/Pentominoed.git
```

**2. Enter the directory**

```bash
cd Pentominoed
```

**3. Compile the files and _RUN_ it simultaneously**

```bash
mkdir -p out

find src/PENTOMINO_V001 -name '*.java' > sources.txt

javac -cp "lib/*" -d out @sources.txt

java --enable-native-access=ALL-UNNAMED -cp "out:lib/*" PENTOMINO_V001.HomeScreen
```

---

# GAME MECHANICS

- **Pentomino Pieces:** Eight different five-cell shapes.
  Meet the eight awkward little shapes you'll be dealing with.

<p align="center">
  <img src="assets/pentominoed-pieces.png" width="550">
</p>

Each piece consists of five cells. Rotate them, mirror them,
and somehow make them fit.
- **Rotation:** Clockwise and counterclockwise rotation.
- **Reflection:** Mirror pieces across the vertical axis.
- **Collision Detection:** Custom collision handling for piece placement and movement.
- **Wall Kicks:** Independent positional adjustments for rotation and reflection.
- **Line Clearing:** Animated column-by-column clearing.
- **Piece Queue:** Preview of upcoming pieces.
- **Scoring:** Points for line clears, soft drops and hard drops.
- **Difficulty Selection:** 10 selectable gravity levels.

# ABOUT THE PROJECT

Obviously, you want to know what is Pentominoed.  
So... there's a bit of a backstory.

Almost everyone has played Tetris and can relate this game with it almost immediately.

(Trust me, this isn't an attempt to recreate THE 'Tetris'.)

So, a movie about Tetris was also released in 2023. Although the movie was a streaming hit, I wasn't watching any movies during that time.

Later, in late October, I caught a glimpse of the Electronika-style tetris from a YouTube Short which uses a small portion of the movie.  
That one glimpse somehow caught my attention and motivated me to make this game.

The only time I played Tetris was when my parents had an old Nokia which ran it. The only mechanics I knew were  
pieces fall, rotate, move, settle, and occasionally disappear when you complete a line.

That was pretty much the extent of my knowledge.

I initially wanted to make a simple falling-block game,  
but I didn't want another ordinary clone sitting among all my  
project folders.  
So I decided to replace the traditional four-cell pieces  
with five-cell pentominoes.

Also, I kept external dependencies to just 1 (JLine). I could've used Swing and finished this in a day, but I wanted to know what Alexey Pajitnov went through while making this. Everything else uses standard Java, even ArrayDeque. Yeah, I could've written my own queue from scratch, but I was coding this during my Mid-Semester exams :)

Apparently, when I started making like the looping Animation system by using Thread.sleep(), which slows the current thread by given number of milliseconds, everything went well and I managed to render every piece within the first day.

Next I added controls using the JLine library which gave me the control to get into the RAW mode of command prompt.

Then, the real challenge began - Collision. When a piece falls on top of another, it has to fit properly. But, it didn't.  
Just like this.

![error1](assets/e1.png)

So, 5 days went by and I couldn't make any progress on Collision.The problem was, I was looping from the bottom to find the cavity end. I figured this out when my exams completed and I came home for vacation and opened the file again.  
Then, when I tried working from the top, I had to comment out 93 lines of code I wrote to failure.

In just 23 lines, I was able to achieve a 'No Error Gameplay'.  
I was proud of myself and also furious with myself at the same time.

Since I was working with only 8 pieces whereas there were like 12, I had to introduce something else. So I did.  
It was Mirror System, which was nothing but just placing the mirror image of the piece instead of the original piece.

It took a considerable amount of Java code,  
testing, debugging, and an unhealthy relationship  
with collision detection.

The result was Pentominoed.

---
#### Third-Party Licenses
Pentominoed uses [JLine](https://github.com/jline/jline3), licensed under BSD 3-Clause. See [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).