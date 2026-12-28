# Ten-PR Implementation and Collaboration Roadmap

This is a proposed sequence for the Class XI prototype. Create an issue for each task, confirm ownership and dependencies, and keep each PR small. Adjust the order if the team discovers a dependency. All PRs target `main` through review; do not commit directly to `main`.

| PR | Proposed focus | Likely files | Completion check |
|---:|---|---|---|
| 1 | Agree route names, count, interfaces, and tie behavior | `docs/DECISIONS.md`, possibly school docs | Team decision recorded; no premature implementation assumptions. |
| 2 | Add simple route input and non-numeric retry handling | `app/src/` (new input helper only if agreed) | Valid integers accepted; blank/text input handled safely. |
| 3 | Check and document count validation | `app/src/TrafficData.java`, `app/tests/test-cases.md` | Negative counts rejected; zero accepted. |
| 4 | Verify traffic classification and boundaries | `app/src/TrafficAnalyzer.java`, `app/tests/test-cases.md` | 0, 30, 31, 70, and 71 produce the documented categories. |
| 5 | Report every route and its traffic condition | `app/src/` | Each entered route is shown with its count and classification. |
| 6 | Recommend minimum-count route and show tie behavior | `app/src/RouteManager.java`, `app/tests/test-cases.md` | Correct minimum selected; equal minimum follows agreed rule (current code selects first). |
| 7 | Support updated traffic counts | `app/src/` | User can enter updates and receive recalculated report, if approved by issue scope. |
| 8 | Handle edge cases and record manual test results | `app/tests/test-cases.md`, relevant `app/src/` fixes | Empty route set, invalid input, ties, and update path checked; actual results recorded. |
| 9 | Review and stabilize component behavior and docs | Relevant `app/src/`, `app/tests/`, `docs/` | Focused fixes and documentation match code; dependencies are reviewed. |
| 10 | Integrate approved complete flow into `app/src/Main.java` | `app/src/Main.java` and directly related tests/docs | Full flow compiles and passes the relevant manual checks; teammate review approves integration. |

## Standard process for every PR

1. Create an issue before starting; describe scope and acceptance checks and assign an owner.
2. Create a feature branch from the team's approved current base.
3. Ask Codex to inspect the relevant files and make the issue-scoped change. Agree before shared interface changes.
4. Compile in BlueJ or with the documented JDK commands. Run relevant manual cases and record what was actually checked.
5. Review the full diff, file list, and behavior. Fix feedback before requesting final review.
6. Open a PR into `main`, include `Closes #123` for the real issue when appropriate, and request teammate review.
7. Merge only after approval and required checks. Do not commit directly to `main`.

The roadmap is a coordination proposal, not evidence that any listed feature is implemented. PR 10 is specifically the `Main.java` integration PR and must wait for completed, reviewed dependencies.
