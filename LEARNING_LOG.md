 # What I learned from each issue

## C1 — Software Development Build Process

### C1-01 — Project Initialization

**What I learned**

- `javac` compiles Java source files (`.java`) into bytecode (`.class`).
- The JVM executes the compiled bytecode.
- The classpath tells Java where to look for compiled classes and external libraries.
- A Java application can be compiled and executed without an IDE or a build tool.

**Practical experiment**

I manually compiled and executed my Java application using PowerShell:

```powershell
javac -d out src/main/java/ro/library/Main.java
java -cp out ro.library.Main
```

The `-d` argument specifies the output directory for the compiled classes, while `-cp` specifies the classpath used during execution.

**Problem encountered**

When running the application in IntelliJ, I received a `ClassNotFoundException`.
However, the application worked when I compiled and executed it manually using PowerShell. This helped me understand that the problem was not in my Java code but in the IntelliJ module configuration. The path was incorrectly configured.
After correcting the configuration, the application ran successfully.

**Conclusion**

I now understand better what happens behind the Run button in IntelliJ.
I also learned that successful compilation does not guarantee successful execution. Runtime errors can be caused by incorrect environment configurations.
Running the application independently of the IDE helped me isolate the problem and identify its cause.

**Why build tools are useful**

>Build tools automate repetitive operations such as compilation, testing and packaging. Instead of manually executing multiple commands, I can define a repeatable build process.
Ant also allows me to define dependencies between targets using the depends attribute, ensuring that the required operations are executed in the correct order.

### C1-02 — Test-Driven Development and Unit Testing

 **Objective**

Learn how to use JUnit and follow the Test-Driven Development (TDD) approach while implementing a penalty calculator for the library management system.

 **What I learned**

- TDD follows three stages: **RED, GREEN and REFACTOR**.
- A unit test should verify a specific behaviour of a component.
- The Arrange–Act–Assert (AAA) pattern helps structure tests clearly.
- Passing all existing tests does not guarantee that the implementation is completely correct.
- Tests should use fixed input values to ensure consistent and repeatable results.
- External dependencies can be added manually through JAR files without using Maven.

 **Design decisions**

I decided to use `LocalDate` because it represents complete calendar dates and supports different months and years.

For the penalty, I chose `long` to represent money in bani. I learned that using `double` for financial calculations can introduce precision problems because of how floating-point numbers are represented.

I designed the `PenaltyCalculator` as a stateless class because I believe it should only be responsible for calculating the penalty, not storing information about individual loans. The necessary dates should be provided by the caller.

I also defined the daily penalty as a `private static final` constant called `PENALTY_PER_DAY_IN_BANI`, so the amount can be changed in one place.

  **Problems encountered and solutions**

My initial implementation calculated the difference between dates using `getDayOfYear()`.

```java
int days = returned.getDayOfYear() - due.getDayOfYear();
```

This worked when both dates belonged to the same year, but it produced incorrect results when the return date was in the following year.

I learned that I should not implement calendar calculations manually when Java already provides functionality for them.

I replaced the calculation with:

```java
long days = ChronoUnit.DAYS.between(due, returned);
```

This handles differences between complete dates, including different years and leap years.

I also added validation for null dates because the calculator cannot perform its operation without both arguments. I learned that using a specific exception, such as `IllegalArgumentException`, is more informative than throwing a generic `RuntimeException`.

 **Test scenarios**

| Scenario | Expected penalty |
|---|---:|
| Book returned on time | 0 bani |
| Book returned early | 0 bani |
| Book returned one day late | 200 bani |
| Book returned five days late | 1000 bani |
| Book returned two days late in the following year | 400 bani |

Null arguments should also be tested using JUnit's `assertThrows()` method.

 **Conclusion**

>The most important thing I learned was that an implementation can appear correct while still containing logical errors. My initial date calculation worked for several scenarios, but it did not cover all possible situations.

>I now understand why identifying edge cases and writing tests before implementing functionality can help prevent bugs.

>I also learned that refactoring means improving the internal structure and readability of existing code without changing its expected behaviour. Having unit tests makes refactoring safer because I can check whether my changes break existing functionality.

### Things to explore further

- Static methods versus stateless instance methods.
- Dependency injection and how it affects class design.
- Testing exceptions using `assertThrows()`.
- Automating compilation and test execution using Apache Ant.

### C1-03 — Manual Builds and Apache Ant

 **Objective**

Understand how Java applications are compiled, tested and packaged independently of an IDE, and automate these operations using Apache Ant.

 **What I learned**

- Java source files must be compiled into bytecode before they can be executed by the JVM.
- The classpath specifies where Java tools search for classes and external libraries.
- Compilation and testing are separate operations. Successful compilation does not guarantee correct application behaviour.
- Ant is an imperative build tool because the developer explicitly defines the operations that need to be executed.
- An Ant project contains properties, targets and tasks.

**Practical implementation**

I created a `build.xml` file containing five targets:

- `clean` — removes previous build output.
- `compile` — compiles production source files.
- `compile-tests` — compiles test source files using the production classes and JUnit as dependencies.
- `test` — executes the unit tests using the JUnit Console Launcher.
- `package` — creates a JAR containing the production classes.

I used `depends` to establish relationships between targets. This allows me to request the final objective without manually executing all the prerequisite operations.

I also configured the JAR manifest with the Main-Class attribute so that the application can be executed using `java -jar`.

 **Problems encountered and solutions**

After installing Ant, the command worked in PowerShell but was not initially recognized in the IntelliJ terminal.

I learned that processes inherit environment variables from their parent processes. Changes to Windows environment variables may not immediately become available to applications that are already running.

Another problem was configuring the classpath when executing JUnit. I initially tried to specify the classpath using the same XML elements used for compilation.

I learned that when running the JUnit Console Launcher with `java -jar`, the production and test classpaths must be provided as arguments to the launcher.

 **Build strategies**

I learned the difference between two build strategies:

- Backward strategy (`depends`): specify the final objective and allow Ant to resolve its prerequisites.
- Forward strategy (`antcall`): explicitly call targets in the desired order.

Shared dependencies can execute only once during a dependency resolution, while separate `antcall` invocations may execute the same targets again.

 **Dependency management**

Ant does not automatically resolve the external dependencies declared through ordinary classpaths. I manually downloaded JUnit and configured its location.

Apache Ivy can extend Ant with dependency management, including resolving and retrieving transitive dependencies.

**Conclusion**

>I now understand what happens behind the Build and Run buttons of an IDE. I can compile my application, execute unit tests and produce a distributable artifact using Ant.

>I also understand why automated tests should be part of the build process. By configuring `failonerror="true"`, a failed test can prevent the packaging of an application.

>One current limitation is that the JUnit classpath uses the Windows path separator, which should be considered when running the build on other operating systems.

>In the next lab, I will explore how Maven simplifies build automation and dependency management.