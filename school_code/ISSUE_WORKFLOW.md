# GitHub Issue Workflow

Create and agree on an issue before starting each roadmap task.

1. Open the repository's **Issues** tab and check for an existing issue covering the task. Avoid duplicate issues.
2. Create an issue with a clear title, the problem or goal, scope, acceptance checks, relevant files, dependencies, and any known limits. For a coding task, name likely files such as `app/src/TrafficAnalyzer.java`.
3. Ask the team to assign one owner and agree on the issue before work begins. Do not claim another member's task without coordination.
4. Create a feature branch for the issue. Include the issue number or short task name if useful, for example `feat/12-route-input`.
5. Work only within the agreed scope. Codex may inspect context and implement the assigned change, but should not commit, push, create a PR, or modify unrelated files without explicit authorization.
6. Open a PR and link the issue in its description with `Closes #123`, replacing `123` with the real issue number. GitHub closes the referenced issue when the PR is merged into the configured default branch.
7. Request review, address feedback, and merge only after approval and required checks. If work is abandoned or superseded, explain that in the issue and close it with an appropriate reason instead of using a false `Closes` reference.

Do not create issues or PRs as part of the documentation-only preparation unless the team explicitly assigns that work.
