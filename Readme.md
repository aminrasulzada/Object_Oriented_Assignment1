# Random Number Generator Analysis (Java)

**Name:** Amin Rasulzada
**Course/Class:** Object Oriented Analysis & Design
**Project:** Random Number Generator & Descriptive Statistics  
**Date:** 2026-02-08  


The program generates random `double` values in the range:

[0, 1)

and calculates the following statistics:

- n (number of values)
- mean
- sample standard deviation
- minimum
- maximum

---

##  Random Number Generators Used

The program compares three Java approaches:

1. `java.util.Random`
2. `Math.random()`
3. `java.util.concurrent.ThreadLocalRandom`

Each generator is tested with multiple sample sizes.

---

##  Expected Behavior

As the sample size **n** increases:

- Minimum value should get closer to **0**
- Maximum value should get closer to **1**
- Mean should approach **0.5**
- Sample standard deviation should approach approximately:

0.288675 (≈ 0.29)

Small deviations are normal for small samples.

---

## Project Structure

The project contains **one Java class**:

Generator.java

Main components:

- `populate()` → generates random values
- `statistics()` → calculates mean, stddev, min, max
- `display()` → prints formatted table output
- `execute()` → runs all test cases
- `main()` → minimal entry point

---

### Compile:
```bash
javac Generator.java
