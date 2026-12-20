# Contributing to TRAFFIX

Welcome! All four team members can contribute, even without a personal laptop.

## Laptop workflow
1. Sign in to GitHub Desktop with your own GitHub account.
2. Clone this repository.
3. Fetch/pull the latest `main`.
4. Create a branch named `feature/<short-task-name>`.
5. Make and test your changes.
6. Commit with a clear message, then push your branch.
7. Open a Pull Request into `main`.
8. Ask a teammate to review before merging.

## BlueJ quick start

Use BlueJ to open, compile, and run the Java project when working on an assigned programming task.

1. **Open the local project.** Clone the TRAFFIX repository to your computer. In BlueJ, choose **Project → Open Project...**, find the cloned `TrafficManagement` folder, and open it. If BlueJ asks you to select a project directory, select the repository folder that contains `src/`.
2. **Find the Java classes.** The project's Java source files are in `src/`: `Main.java` is the entry point, `TrafficData.java` stores route data, `TrafficAnalyzer.java` classifies counts, and `RouteManager.java` compares routes. Read the relevant class and the project notes before changing code. Do not edit generated BlueJ files as a substitute for source files.
3. **Open and compile classes.** Open a class from BlueJ's class diagram to read its code. Use **Compile** in the editor to compile that class, or use **Compile** in the main project window to compile the project. Fix any reported errors in the source, then compile again.
4. **Run the application when available.** Once `Main` contains the implemented program, right-click `Main` in the class diagram and choose `void main(String[] args)` to run it. Follow the console prompts. The current repository may still contain only the starter placeholder, so a complete interactive application might not be available yet.
5. **Work on your assigned task.** Agree on the task and files with the team first. Make a focused change on your feature branch, and coordinate with teammates before changing shared class methods or interfaces.
6. **Check your changes.** Compile the project in BlueJ and run the relevant program path if it has been implemented. Compare the behavior with the documented algorithm and test cases. Review the changed-file list and confirm it contains only files for your task; explain anything that could not be run.
7. **Submit a Pull Request.** Commit your reviewed changes on your feature branch, push that branch using GitHub Desktop, then create a Pull Request into `main`. Describe the task and checks performed, and ask a teammate to review it. Do not commit directly to `main` or merge before the required review.

## No laptop?
- Use GitHub in a mobile browser to read Issues, review changes, discuss work, and edit small documentation files.
- For Java coding, use GitHub Codespaces in a browser on a suitable computer or tablet. Check the current free quota before starting and do not enable paid usage for this school project.
- Or pair with a teammate using a shared computer. Sign in with your own GitHub account and make sure your contribution is committed under your account.
- Never share GitHub passwords or use one shared account.

## Team rules
- One person owns a file/task at a time unless the team agrees otherwise.
- Do not push directly to `main`; use feature branches and Pull Requests.
- Pull the latest `main` before starting work.
- Keep each Pull Request focused on one task.
- Discuss changes to shared class interfaces before implementing them.
- Never commit passwords, API keys, or personal information.

## Suggested task split
Adjust this together based on everyone's interests and strengths.

| Work area | Suggested responsibility |
|---|---|
| Program flow and input | Member 1 |
| Traffic density classification | Member 2 |
| Route recommendation | Member 3 |
| Test cases, documentation and output checks | Member 4 |

Everyone should understand and be able to explain the complete program for the demonstration.
