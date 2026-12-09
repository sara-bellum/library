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