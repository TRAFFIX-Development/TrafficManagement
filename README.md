# TRAFFIX
### Intelligent Road Traffic & Route Management System

**TRAFFIX** is a Java-based, rule-driven expert system developed as a Class XI Computer Science project. It analyses manually entered vehicle counts across a set of routes, identifies congested roads, and recommends a route with the lowest reported traffic count.

| Project detail | Information |
|---|---|
| Status | In development |
| Language | Java |
| IDE | BlueJ |
| Repository | [TRAFFIX-Development/TrafficManagement](https://github.com/TRAFFIX-Development/TrafficManagement) |


## Project team

TRAFFIX is developed collaboratively by the following team:

| Team member | GitHub profile | Role |
|---|---|---|
| Hardik Basu | [@Hbasu5](https://github.com/Hbasu5) | Contributor · Maintainer · Organization Owner · Repository Admin |
| Rehan Mallick | [@R3y-Chan](https://github.com/R3y-Chan) | Contributor · Maintainer · Repository Admin |
| Ahir Saha | [@DarkXypher](https://github.com/DarkXypher)  | Contributor · Maintainer |
| Rudranil Nath | GitHub profile pending | Contributor · Maintainer · GitHub access pending |
| Ujan Saha | [@UjanSaha123](https://github.com/UjanSaha123)  | Contributor · Maintainer |

*GitHub profile links and repository access for Ahir Saha and Rudranil Nath will be added once their accounts are created and invited.*

---

## 1. Project overview

TRAFFIX demonstrates how a simple expert system can use predefined rules and user-provided information to support a routing decision.

The system is designed to:
- Accept vehicle counts for multiple routes.
- Classify each route by traffic density.
- Identify routes experiencing heavy congestion.
- Display less-congested alternatives.
- Recommend the route with the lowest reported vehicle count.
- Recalculate recommendations when the user enters updated traffic information.

> **Scope:** This is an educational simulation. It uses manually entered vehicle counts and fixed thresholds. It does not use live traffic feeds, GPS, maps, sensors, journey-time estimates, or real-time navigation services. A lower vehicle count is only the project's simple route-selection indicator.

## 2. Traffic classification rules

The thresholds below are taken from the school project brief:

| Number of vehicles | Traffic condition |
|---:|---|
| 0–30 | Low traffic |
| 31–70 | Moderate traffic |
| Above 70 | Heavy traffic |

## 3. Example

Sample input from the project brief:

| Route | Vehicles entered | Traffic condition |
|---|---:|---|
| Route A | 85 | Heavy |
| Route B | 45 | Moderate |
| Route C | 20 | Low |
| Route D | 95 | Heavy |

**Recommended route:** Route C  
**Reported vehicle count:** 20

The recommendation is based on the lowest vehicle count among the entered routes.

---

## 4. Repository structure

Each top-level folder has a specific purpose. Please place new files in the appropriate location so the project remains easy for all team members to understand.

```text
TrafficManagement/
│
├── .github/
│   └── PULL_REQUEST_TEMPLATE.md
│
├── docs/
│   ├── algorithm.md
│   └── design.md
│
├── src/
│   ├── Main.java
│   ├── TrafficData.java
│   ├── TrafficAnalyzer.java
│   └── RouteManager.java
│
├── tests/
│   └── test-cases.md
│
├── .gitignore
├── CONTRIBUTING.md
├── LICENSE.md
├── README.md
└── SECURITY.md
```

### `.github/` — GitHub configuration

**Purpose:** Repository-level templates and collaboration configuration.

**What belongs here:**
- Pull Request templates.
- Issue templates.
- GitHub Actions workflows, if the team adds automation later.
- `CODEOWNERS`, if the team later wants to assign reviewers by file path.

**Current file:** `.github/PULL_REQUEST_TEMPLATE.md` provides a common format for PR descriptions.

**Do not put:** Java application code, school-project notes, or test-case records here.

### `docs/` — Project documentation

**Purpose:** Explain how TRAFFIX is planned and how its logic is supposed to work.

**What belongs here:**
- `algorithm.md` — step-by-step algorithm from the school brief, including agreed changes.
- `design.md` — class responsibilities, program flow, design decisions, and agreed method/class interfaces.
- Future flowcharts, diagrams, and other project documentation.

**Use this folder when:** You are changing the written explanation, algorithm, design, or diagrams without changing the Java implementation.

**Do not put:** `.java` source files or test-result tables that belong in `tests/`.

### `src/` — Java source code

**Purpose:** Contains the Java classes that make up the TRAFFIX application and are opened, compiled, and tested in BlueJ.

| File | Responsibility |
|---|---|
| `Main.java` | Intended program entry point. The current file is a starter placeholder; the complete application flow and user interaction still need to be implemented. |
| `TrafficData.java` | Stores a route's name and vehicle count. |
| `TrafficAnalyzer.java` | Classifies a vehicle count as Low, Moderate, or Heavy. |
| `RouteManager.java` | Compares route counts and identifies the least-congested route. |

**What belongs here:**
- New or updated `.java` classes.
- Methods that implement input, classification, reporting, route selection, and update handling.
- Small code refactors directly related to the application.

**Use this folder when:** You are changing what the Java program does.

**Before opening a PR:** Open the project in BlueJ, compile the classes, run the relevant program path, and report what you tested.

### `tests/` — Test cases and expected results

**Purpose:** Record how the team checks that TRAFFIX behaves as intended.

**Current file:** `test-cases.md`.

**What belongs here:**
- Sample route inputs and expected traffic classifications.
- Boundary checks for 0, 30, 31, 70, and 71 vehicles.
- Invalid-input cases, such as negative counts or non-numeric input.
- Route-selection and equal-count/tie cases.
- Updated-traffic scenarios.
- Actual results observed during manual testing.

**Use this folder when:** You are adding or correcting test scenarios, expected outputs, or test records.

**Note:** The current tests are documented test cases for manual checking in BlueJ; this folder is not yet an automated JUnit test suite.

### Root-level files

| File | Purpose |
|---|---|
| `README.md` | Project introduction, structure, and contributor guide. |
| `CONTRIBUTING.md` | Team workflow and contribution rules. |
| `LICENSE.md` | Licence terms for reuse and distribution. |
| `SECURITY.md` | Responsible vulnerability-reporting guidance. |
| `.gitignore` | Files Git should not track. |

---

## 5. How to create a Pull Request for one specific folder

A Pull Request (PR) proposes changes from your working branch into `main`. **To make a PR for a particular folder, keep that branch's changes limited to the folder you are working on.**

### Choose the right branch name

| Your task | Example branch name | Files you should normally change |
|---|---|---|
| Update an algorithm or design note | `docs/update-algorithm` | `docs/**` |
| Add or fix Java functionality | `src/add-traffic-input` | `src/**` |
| Add test scenarios | `tests/add-boundary-cases` | `tests/**` |
| Change a PR template or workflow | `chore/update-github-template` | `.github/**` |

### Step-by-step workflow (GitHub Desktop)

1. **Synchronise first:** Open GitHub Desktop, select the TRAFFIX repository, switch to `main`, click **Fetch origin**, then **Pull origin**.
2. **Create a branch:** Select **Branch → New Branch**. Use a descriptive name from the table above. Create it from the updated `main`.
3. **Work in the correct folder:** Edit only the files needed for your task. For example, a documentation-only task should change files under `docs/`, not Java files under `src/`.
4. **Test or check your work:**
   - For `src/`: compile and run the relevant classes in BlueJ.
   - For `tests/`: check that each test has clear input and expected output.
   - For `docs/`: check headings, links, filenames, and technical accuracy.
   - For `.github/`: check that the template or workflow matches the team's process.
5. **Commit:** In GitHub Desktop, review the changed-file list. Select only the files relevant to this task. Use a clear message, such as `docs: clarify algorithm steps`, `feat: add route input`, or `test: add traffic boundary cases`.
6. **Publish:** Click **Publish branch** (or **Push origin** if the branch was already published).
7. **Open the PR:** Click **Create Pull Request** in GitHub Desktop, or open the repository on GitHub and select **Pull requests → New pull request**.
8. **Check the comparison:** Set the base to `main` and compare it with your feature branch.
9. **Check “Files changed”:** Confirm that the changed paths are only in the intended folder. If unrelated files appear, remove those changes from the branch or split them into a separate PR.
10. **Describe and request review:** Explain the change, mention the related Issue (if any), state what you tested, and request a review from a teammate.
11. **Merge after approval:** The protected `main` branch requires a Pull Request and an approving review. Merge only after the review and checks are complete.

### Example: a PR only for `docs/`

Suppose you are correcting the algorithm description:

- Branch: `docs/update-algorithm`
- File edited: `docs/algorithm.md`
- Commit message: `docs: clarify traffic classification steps`
- Base branch: `main`
- Compare branch: `docs/update-algorithm`
- Files changed should show: `docs/algorithm.md` only.

The PR title could be: **`docs: update traffic-management algorithm`**.

### Can a PR include more than one folder?

Yes. GitHub allows it, but keep a PR focused on one related task. Sometimes a code change and its directly related test update belong together; explain both in the PR description. Do not split a single change artificially if doing so would make it difficult to review.

> GitHub does not automatically restrict a PR to one directory just because of its branch name. The contributor must check the **Files changed** tab. Folder-based reviewer rules can be added later with `CODEOWNERS` if the team needs them.

---

## 6. Contribution rules

- Read [CONTRIBUTING.md](CONTRIBUTING.md) before starting.
- Check the open [Issues](https://github.com/TRAFFIX-Development/TrafficManagement/issues) and coordinate task ownership with the team.
- Use your own GitHub account; never share account credentials.
- Create a feature branch from the latest `main`.
- Keep PRs focused and review the changed-file list before submitting.
- Do not push directly to `main`.
- Never commit passwords, API keys, or personal information.

## 7. Project documents

- [Algorithm](docs/algorithm.md)
- [Design notes](docs/design.md)
- [Manual test cases](tests/test-cases.md)
- [Contribution guidelines](CONTRIBUTING.md)
- [Security policy](SECURITY.md)
- [License](LICENSE.md)

---

**TRAFFIX Development**  
*Class XI Computer Science · Expert System for Road-Traffic Management*
