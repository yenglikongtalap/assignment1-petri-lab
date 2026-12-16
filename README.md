# Petri Lab: Grow Your First Colony

## 1. About the Project

Petri Lab is a small Java program that simulates microorganisms living in a Petri dish.
Each microbe has its own name, species, energy and size. It can eat, lose energy, divide and die. The PetriDish class stores the microbes in an array and controls how the colony changes over time.

## 2. How to Compile and Run
Java 17 or newer is required.
Compile the project:

javac -d out src/*.java

Run the simulation:

java -cp out Main

Run the tests:

java -cp out PetriTests

## 3. Screenshots

### Main Output
[C:\Users\EnLike\IdeaProjects\untitled\docs\screenshots\main.png](jetbrains://idea/navigate/reference?project=untitled&path=docs%2Fscreenshots%2Fmain.png)

### PetriTests Output
[docs/screenshots/tests.png](jetbrains://idea/navigate/reference?project=untitled&path=docs%2Fscreenshots%2Ftests.png)

## 4. Reflection
**Why is there no setter for species, energy and generation?**

Species is final because it should stay the same after a microbe is created. Energy changes through eat(), live() and divide(). I did not add a setter because these methods already control how energy changes and keep it within the required range. Generation changes only when a microbe divides, so it is updated inside divide().

**Why does tick() save the value of count before division?**

The before variable stores the number of microbes at the beginning of the tick. This makes sure that only the microbes already in the dish are processed during the current tick. New daughters are added to the array but start their life cycle from the next tick.

**One bug I encountered and how I fixed it:**
At first, IntelliJ IDEA could not find the Microbe and PetriDish classes in Main.java. I checked the project structure and made sure that all Java files were placed directly inside the src folder and had the correct class names. After fixing the project structure, the errors disappeared and the program compiled correctly.

## 5. AI Use

I used ChatGPT and Google Gemini as additional tools while working on this assignment. I mainly used them to understand the assignment requirements, clarify Java OOP concepts and get explanations of how different methods should work. I also used them to review parts of my code, check for possible mistakes and understand how to fix errors during development. ChatGPT and Gemini were used as support while working on the Microbe, PetriDish, Main and PetriTests classes. However, I made the final changes to the code myself, tested the methods and checked the program in IntelliJ IDEA. I also created the UML class diagram myself and prepared the project structure and documentation.