# Petri Lab: Grow Your First Colony

OOP (Java) · Assignment 1

## 1. What the program does

The program simulates microbes in a Petri dish. A `Microbe` has a name, species, energy, size and generation. Every tick it burns energy (bigger microbes burn more), it can eat, it divides into two when its energy is 80 or more, and it dies when its energy reaches 0. A `PetriDish` keeps the microbes in a fixed-size array and moves time forward with `tick()`. All fields are private and every constructor and setter checks its input, so invalid values are replaced with defaults or rejected.

## 2. How to compile and run

Java 17 or newer:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

Main output (validation, divisions, Titan starves in tick 8 and is removed):

![Main output]
![Main output](main.png.jpeg)


All tests passing (11 passed, 0 failed):
![Tests](test.png)

Class diagram:
<img width="1748" height="775" alt="classes" src="https://github.com/user-attachments/assets/b2a18d70-9676-4d4f-8d70-cdff5c5ec745" />




## 4. Questions

**Why is there no setter for species, energy and generation?**
`species` is final, because a microbe cannot change its species. `energy` must change only through the rules: `eat()` adds it (max 100), `live()` burns it and `divide()` halves it. With a setter, anyone could skip these rules. `generation` is set only by `divide()` for the daughter, so the family history stays correct.

**Why does `tick()` save `before`?**
`add()` increases `count` during the loop. If the loop used `count`, new daughters would also `live()` and lose energy in the same tick they were born. Saving `before` means only the microbes that were in the dish at the start of the tick live and divide, and the code stays correct even if the rules change.

**A bug I met and how I fixed it**
PetriDish did not compile: "cannot find symbol: method isAlive()" and "getEnergy()". I had forgotten to write the getters in `Microbe`. I added all getters and it compiled. Also, a Cyrillic microbe name printed as `?????` in the console, so I changed it to Latin letters.

## 5. AI use

Tool: Claude (Anthropic).
- Explained the class structure and gave method skeletons for Microbe, PetriDish, Main and PetriTests; I wrote the code.
