# Setup Instructions

### Environment
* **Java Version:** JDK 21
* **IDE:** IntelliJ IDEA
* **OS:** Windows

### Setup Steps
1.  Install the JDK from the Oracle or OpenJDK website.
2.  Set the `JAVA_HOME` environment variable to the JDK installation path.
3.  Add `%JAVA_HOME%\bin` to your system `PATH`.
4.  Verify installation by running `java -version` in the terminal.

### Hello World Verification
To verify the setup, we created a simple `Main.java` that prints to the console:
```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Output:
```
Hello, World!
```