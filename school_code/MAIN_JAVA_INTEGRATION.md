# Main.java Integration Plan

## Current status

`app/src/Main.java` is a starter entry point. It prints a banner and the message `Project starter is ready. Implementation pending.` It does not yet read input, display route conditions, recommend a route, or repeat with updated counts.

## Reserved integration PR

PR 10 in the [roadmap](TEN_PR_ROADMAP.md) is the planned integration PR for `app/src/Main.java`. It should happen after route input, validation, classification/reporting, route recommendation, and update behavior have been implemented and reviewed in their focused PRs.

## Integration expectations (proposed)

The approved `Main` flow should coordinate existing classes rather than duplicate their logic:

1. Show the available route names and obtain vehicle counts.
2. Reject invalid input safely; `TrafficData` and `TrafficAnalyzer` already reject negative counts, but non-numeric console handling is not implemented yet.
3. Store route information in a `TrafficData[]` unless the team explicitly agrees to a different simple interface.
4. Call `TrafficAnalyzer.classify` to report each route's condition.
5. Call `RouteManager.findLeastCongestedRoute` to find the minimum count. Its current tie rule selects the first route.
6. Ask whether the user wants to enter updated counts, then recalculate and report if that feature is approved.

Before merging, confirm the integrated program compiles in BlueJ, run the relevant manual cases, review input edge cases, and obtain teammate approval. Do not integrate unfinished or unreviewed code merely to complete the roadmap item.
