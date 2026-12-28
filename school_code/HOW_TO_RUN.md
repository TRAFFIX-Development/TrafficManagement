# How to Compile and Run TRAFFIX

## Current project structure

The application Java files are directly in `app/src/`: `Main.java`, `TrafficData.java`, `TrafficAnalyzer.java`, and `RouteManager.java`. The manual scenarios are in `app/tests/test-cases.md`. The root `school_code/` folder contains guides and separate school-code artifacts; it is not the application source directory.

## BlueJ

Open the repository's `app` folder as a BlueJ project. If BlueJ does not recognize it as a project, use BlueJ's project creation/open workflow for that folder and confirm that the four `.java` files in `src/` appear in the class diagram. Open a class to inspect it, then use BlueJ's Compile command for the class or project.

At present, `Main` only prints a banner and a starter message. After compiling, right-click `Main` in the class diagram and select its `void main(String[] args)` method to run that placeholder. Do not expect interactive prompts until the application flow is implemented.

## Terminal (JDK required)

From the repository root, compile the actual application source files into a temporary output folder:

```text
javac -d app\out app\src\Main.java app\src\TrafficData.java app\src\TrafficAnalyzer.java app\src\RouteManager.java
```

Then run the existing entry point:

```text
java -cp app\out Main
```

These commands use standard JDK tools and the current default-package source layout. On macOS or Linux, use `app/src/*.java` and `app/out` in place of the Windows separators. The output folder may be created by `javac`; check `.gitignore` or remove generated output before committing if it is not ignored.

Expected current output ends with:

```text
Project starter is ready. Implementation pending.
```

The current tests are documented manual scenarios, not executable automated tests. Once input and reporting are implemented, run relevant cases in BlueJ and record actual results separately from expected results.
