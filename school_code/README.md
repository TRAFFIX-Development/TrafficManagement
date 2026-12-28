# TRAFFIX School Code Documentation

This folder contains guides for coordinating the Class XI Java project. The active starter application is in [`../app/src/`](../app/src/); manual test scenarios are in [`../app/tests/test-cases.md`](../app/tests/test-cases.md). The Java program is not yet a complete interactive application: `Main.java` currently prints a starter message.

## Guides

- [Instructions for contributors and Codex](INSTRUCTIONS.md)
- [How to compile and run](HOW_TO_RUN.md)
- [How to upload contributions](HOW_TO_UPLOAD.md)
- [Where files belong](WHERE_TO_UPLOAD.md)
- [Main.java integration plan](MAIN_JAVA_INTEGRATION.md)
- [GitHub issue workflow](ISSUE_WORKFLOW.md)
- [Expected inputs and validation](EXPECTED_INPUT.md)
- [Expected output](EXPECTED_OUTPUT.md)
- [Ten-PR roadmap](TEN_PR_ROADMAP.md)
- [Planned improvements and limitations](PLANNED_IMPROVEMENTS.md)

## Complete contribution workflow

1. Agree on a task with the team and check the [ten-PR roadmap](TEN_PR_ROADMAP.md).
2. Create a GitHub issue describing the task, acceptance checks, and dependencies. Assign an available team member.
3. Create a feature branch from the team's current approved base. Do not work directly on `main`.
4. Ask Codex to inspect the relevant code and make only the issue's agreed change. Keep each PR focused and do not integrate unfinished or unreviewed code.
5. Compile and manually check the relevant behavior using [HOW_TO_RUN.md](HOW_TO_RUN.md). Compare results with the expected behavior guides and existing manual test cases.
6. Review the complete diff, verify only intended files changed, and commit on the feature branch.
7. Push the feature branch and open a PR into `main`. Include `Closes #123` (with the real issue number) in the PR description when it fully resolves that issue.
8. Request a teammate review, address feedback, and merge only after approval and required checks. Never commit directly to `main`.

PR 10 is reserved for integrating the completed, approved application flow into `app/src/Main.java`. It depends on the earlier functionality being complete and reviewed; it must not serve as a place to hide unfinished integration work.

## Project scope and current status

The school project is a simple Java traffic-management simulation. It accepts route vehicle counts, classifies traffic, identifies congestion, recommends the route with the smallest reported count, and is intended to support updated data. The thresholds are 0–30 Low Traffic, 31–70 Moderate Traffic, and above 70 Heavy Traffic. Counts are a classroom indicator, not journey-time or live traffic information.

Current implementation facts:

- `app/src/TrafficData.java` stores a route name and count and rejects blank names and negative counts.
- `app/src/TrafficAnalyzer.java` returns the three documented classification strings and rejects negative counts.
- `app/src/RouteManager.java` finds the index of the minimum-count route; equal minimums select the first route. It rejects a null or empty route array.
- `app/src/Main.java` prints a banner and “Project starter is ready. Implementation pending.” It does not collect route input yet.
- `app/tests/test-cases.md` documents expected scenarios; it is not an automated test suite.

The separate [`main.java`](main.java) and [`post-implementation/TrafficClassifier_Func.java`](post-implementation/TrafficClassifier_Func.java) are school-code artifacts, not classes in `app/src/` and not currently connected to `Main`. At final verification, `main.java` exists but is empty; its intended contents should be confirmed by the team before relying on it.
