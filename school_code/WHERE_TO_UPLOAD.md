# Where Files Belong

Use the existing repository layout. Do not create a second application source tree.

| Work | Correct location | Notes |
|---|---|---|
| Application Java classes | `app/src/` | Existing classes are `Main.java`, `TrafficData.java`, `TrafficAnalyzer.java`, and `RouteManager.java`. |
| Manual test scenarios and records | `app/tests/` | Current file: `test-cases.md`. These are documented cases, not JUnit tests. |
| General project notes | `docs/` | Existing overview, roadmap, decisions, and team roles are there. |
| School contributor guides | `school_code/` | The requested Markdown guides are placed directly here. Existing Java artifacts in this folder are separate from the application. |
| Repository contribution rules | repository root | `CONTRIBUTING.md` is the shared contribution guide. |

Do not put application classes into `school_code/` or tests into `app/src/`. Do not move, rename, or overwrite existing files without team agreement. A PR should include only files relevant to its issue.
