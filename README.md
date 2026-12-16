Petri Lab – Assignment 1

1. What the program does: 
Simulates a Petri dish containing microbes. Each microbe has energy and size,
eats food, spends energy every tick according to its size, can divide when
energy ≥ 80, and dies when energy reaches 0. The dish advances time with
tick(), feeds all microbes, removes dead ones, and reports statistics.


2. How to compile and run

1. javac -d out src/*.java
2. java -cp out Main
3. java -cp out PetriTests


3. 1 why is there no setter for species, energy and generation? 
species is final which means that it cannot be changed after the microbe is created. A microbe keeps its original species throughout its life. Energy is changed only through eat(), divide(), and live() methods, which prevents energy from being set to an invalid value or changed without following the program's rules. Generation is determined automatically, a new microbe starts at gen 1 and a daughter receives parent's gen + 1 when it divides, A setter is unnecessary.


3. 2 Why does tick() save before, even though a daughter (energy ≤ 50) could not divide in its first tick anyway? 
The variable before stores the number of microbes present at the beginning of the tick. This ensures that newly created daughters are not processed during the same tick. Even though a daughter starts with at most 50 energy and cannot divide immediately, using before keeps the simulation consistent. Every microbe gets its turn once per tick, and new microbes start participating from the next tick only. It also prevents newly added microbes from being processed unexpectedly if the diviision rules change in the future.

3. 3 A bug i faced
the microbe would eat more than it could, even if it had 0-100 energy at the start and could get more or less than this gap, it could have 70 energy, gain 40 energy from food and eventually get 110 energy which is beyond the gap, so i added "room" variable which is the max amount of food a microbe could eat out of given food so it doesnt exceed 100 energy gap, and it consumes the room only if food is more than the room
