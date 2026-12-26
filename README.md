# Flappy Bird Java

A Flappy Bird clone in Java Swing. James Krape and Sidney Evans wrote it in May 2017 as a high school final project. The package name, `com.sidnames`, is both of our names combined.

![The bird flying between two pipes](docs/screenshot.png)

## Play it

Download `flappy-bird.jar` from the [latest release](https://github.com/jameskrape/flappy-bird-java/releases/latest) and double-click it, or run `java -jar flappy-bird.jar`. You need Java 8 or newer.

## Build it

You need a JDK (tested with 21). From this folder:

```
javac -d out src/com/sidnames/flappy/*.java
jar cfe flappy-bird.jar com.sidnames.flappy.GameWindow -C out . art
```

Click or press space to flap. The game speeds up at 10 and 20 points.
