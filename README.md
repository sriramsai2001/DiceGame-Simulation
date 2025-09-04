# Dice Game Simulation

## Overview

A simulation of a dice game where the goal is to minimize score according to defined rules (removing 3's or lowest dice). The project runs 10,000 simulations by default and outputs the distribution of total scores.

## Requirements

- Java 17+
- Maven 3.x

## Run Instructions

```bash
mvn -q -DskipTests package
java -cp target/classes app.Main
```
