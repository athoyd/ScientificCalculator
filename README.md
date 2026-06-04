# Scientific Calculator 🧮

A feature-rich Scientific Calculator built with Java and Swing GUI, developed as part of a Programming 3 course project.

## Features

- ➕ **Basic Calculations** — Addition, subtraction, multiplication, division
- 📐 **Advanced Calculations** — Trigonometry (sin, cos, tan), logarithms, square root, power
- 🔢 **Permutation & Combination** — nPr and nCr calculations
- 🔄 **Number Conversions** — Binary to Decimal, Decimal to Binary, Decimal to Hexadecimal, Binary to Hexadecimal
- 📊 **Vector Functions** — Vector operations
- 🕓 **Calculation History** — View, save, and load your past calculations

## Project Structure

```
ScientificCalculator/
├── src/
│   ├── Main.java                  # Entry point
│   ├── CalculatorGUI.java         # GUI layout and event handling
│   ├── MathOperations.java        # All math logic
│   └── CalculationHistory.java    # History save/load
├── test/
│   └── CalculatorTest.java        # JUnit 5 unit tests
├── Documentations/                # Project documentation PDF
├── .gitignore
└── README.md
```

## Requirements

- Java JDK 8 or higher
- JUnit 5 (for running tests)

## How to Run

### 1. Clone the repository
```bash
git clone https://github.com/athoyd/ScientificCalculator.git
cd ScientificCalculator
```

### 2. Download JUnit 5 (for tests only)
```bash
mkdir lib
curl -L -o lib/junit-platform-console-standalone.jar https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.1/junit-platform-console-standalone-1.10.1.jar
curl -L -o lib/junit-jupiter-api.jar https://repo1.maven.org/maven2/org/junit/jupiter/junit-jupiter-api/5.10.1/junit-jupiter-api-5.10.1.jar
curl -L -o lib/junit-jupiter-engine.jar https://repo1.maven.org/maven2/org/junit/jupiter/junit-jupiter-engine/5.10.1/junit-jupiter-engine-5.10.1.jar
```

### 3. Compile
```bash
mkdir bin
javac -cp "lib/*" -d bin src/*.java
```

### 4. Run the Calculator
```bash
java -cp "bin;lib/*" Main
```

> **Mac/Linux users:** replace the semicolon with a colon → `java -cp "bin:lib/*" Main`

## Running Tests

```bash
javac -cp "lib/*" -d bin src/*.java test/*.java
java -cp "bin;lib/*" org.junit.platform.console.standalone.ConsoleLauncher --scan-classpath
```

## How to Use

| Mode | Description |
|------|-------------|
| Basic Calculations | Enter numbers and use +, -, *, / operators |
| Advanced Calculations | Access trig, log, sqrt functions from dropdown |
| Permutation & Combination | Enter n and r values |
| Number Conversions | Select conversion type and enter your number |
| Vector Functions | Enter vector values for operations |
| Calculation History | View from the menu bar → saved across sessions |

## Author

**Athoy Debnath** 

## License

This project is for educational purposes.