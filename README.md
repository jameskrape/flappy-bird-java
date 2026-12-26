# Flappy Bird Java

A Flappy Bird clone in Java Swing. James Krape and Sidney Evans wrote it in May 2017 as a high school final project. The package name, `com.sidnames`, is both of our names combined.

## Looking back

This project is pretty nostalgic for me. I took two years of computer science in high school, and when I started, building something like this seemed impossible. By the end, Sidney and I had a working game, and I thought that was really cool.

Those classes really fueled my drive to get into computer science and analytics. I think it's important to look back at what you've built and see how far you've come since then. If you found this repo, I'd encourage you to do the same with the things you've written and built in the past.

![Gameplay: the bird flies through five sets of pipes, then hits the ground](docs/gameplay.gif)

## Play it

Download `flappy-bird.jar` from the [latest release](https://github.com/jameskrape/flappy-bird-java/releases/latest) and double-click it, or run `java -jar flappy-bird.jar`. You need Java 8 or newer.

## Build it

You need a JDK (tested with 21). From this folder:

```
javac -d out src/com/sidnames/flappy/*.java
jar cfe flappy-bird.jar com.sidnames.flappy.GameWindow -C out . art
```

Click or press space to flap. The game speeds up at 10 and 20 points.
