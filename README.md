# Flappy Bird Java

A Flappy Bird clone in Java Swing. James Krape and Sidney Evans wrote it in May 2017 as a high school final project. The package name, `com.sidnames`, is both of our names combined.

![The bird flying between two pipes](docs/screenshot.png)

## Run it

You need a JDK (tested with 21). From this folder:

```
javac -d out src/com/sidnames/flappy/*.java
java -cp out com.sidnames.flappy.GameWindow
```

Click or press space to flap. The game speeds up at 10 and 20 points.

## What changed in 2026

The game is still the 2017 code. In 2026 it got new artwork, some renamed variables, and a fix for new top pipes appearing in the wrong place. The original drew plain colored rectangles.
