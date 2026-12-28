# How to Upload a Contribution

Uploading means committing on your feature branch, pushing that branch, and opening a Pull Request. Do not commit directly to `main`.

1. Confirm your issue and assigned task are ready, then create a feature branch from the team-approved current base. Use a clear name such as `feat/route-input`.
2. Make the focused change and compile/check it. Review the whole diff and confirm that only the intended files changed.
3. Stage only the files for the task. In GitHub Desktop, review the changed-file list before committing; in a terminal, use `git status` and explicitly name intended paths with `git add`.
4. Commit with a short message that describes the change, for example `feat: add route input validation`.
5. Push/publish the feature branch to GitHub. Do not force-push or push to `main`.
6. Open a Pull Request with base `main` and compare branch your feature branch. Summarize the change, issue, and checks. Add `Closes #123` in the PR description when the PR completes issue 123.
7. Request a teammate review, respond to comments, and wait for approval and required checks before merging. Follow repository branch protection.

Never upload passwords, keys, private personal information, generated IDE files, or unrelated changes. Codex must not commit or push unless the owner has explicitly authorized that action.
