# Java Swing Calculator

A Java Swing desktop calculator with a companion browser version. It supports addition, subtraction, multiplication, division, decimals, percentages, sign toggle, and backspace.

[Open the web calculator](https://shahariarfahimdev.github.io/Java-Swing-Calculator/index.html)

## Run in Eclipse

Open `src/Calculator.java`, right-click the file, and select **Run As → Java Application**. If your project uses Java 8, set the Eclipse compiler compliance level to `1.8`.

## Run from the terminal

With JDK 8 or later installed, run these commands from the project folder:

```cmd
mkdir out
javac -encoding UTF-8 -d out src\Calculator.java
java -cp out Calculator
```

## Try it

- `7 + 3 =` displays `10`.
- `9 / 2 =` displays `4.5`.
- `50 %` displays `0.5`.
- `8 / 0 =` displays `Error`. Press `C` to reset.

