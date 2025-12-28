# JVM Basics

### JDK, JRE, and JVM
* **JDK (Java Development Kit):** This is the full toolkit for developers. It includes the compiler (`javac`), tools to run Java, and the JRE. You need this to *write* code.
* **JRE (Java Runtime Environment):** This is the package needed to *run* Java programs. It contains the JVM and standard libraries but does not include the compiler.
* **JVM (Java Virtual Machine):** The engine that actually executes Java code. It translates the bytecode into machine-specific instructions for your computer's hardware.

### Bytecode
When we compile a `.java` file, the compiler produces a `.class` file containing **Bytecode**. This is a special set of instructions that is not readable by humans or the computer's CPU directly. It is an intermediate language designed specifically for the JVM.

### Write Once, Run Anywhere (WORA)
This phrase means that a compiled Java program (Bytecode) can run on any device that has a JVM. You don't need to rewrite or recompile your code for Windows, Mac, or Linux separately. The JVM on that specific machine handles the translation from Bytecode to the local hardware commands.