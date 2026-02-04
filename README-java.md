Simple Java project

Files:
- src/Main.java — simple `main` printing a message.

Compile and run (requires `javac` and `java` on PATH):

Compile to an output directory and run with the package-qualified main class:

```bash
javac -d out src/com/example/*.java
java -cp out com.example.Main
```

Or build with a tool like Maven/Gradle if you prefer a fuller setup.
