# Instructions for Codex and Contributors

## Before starting

- Read the issue, `CONTRIBUTING.md`, and relevant project notes.
- Inspect the actual files and current branch. Do not assume a documented feature exists.
- Agree on the task, files, and acceptance checks with the team before editing shared interfaces.
- Keep the school scope: a Java console-style traffic-count simulation suitable for BlueJ and Class XI.

## Working with Codex

Give Codex one assigned issue at a time. State the permitted files, requested behavior, and checks. Codex should inspect existing code, make a focused change, explain what it changed, and show the diff. Do not ask Codex to commit, push, or open a PR unless the project owner explicitly approves those actions. Codex must not invent test results or describe proposed behavior as implemented.

For implementation tasks, preserve the simple existing classes and Java style. Coordinate changes to shared method signatures before making them. Keep unrelated cleanup out of the PR.

## Review and completion

Compile the project in BlueJ or with the commands in [HOW_TO_RUN.md](HOW_TO_RUN.md). Run applicable manual cases from `../app/tests/test-cases.md`. Inspect boundary values 0, 30, 31, 70, and 71, invalid negative values, minimum-route selection, and ties when relevant. Review the entire diff and verify file placement using [WHERE_TO_UPLOAD.md](WHERE_TO_UPLOAD.md).

The application flow in `Main.java` should be added only in PR 10 after dependent features are finished and reviewed, as described in [MAIN_JAVA_INTEGRATION.md](MAIN_JAVA_INTEGRATION.md).
