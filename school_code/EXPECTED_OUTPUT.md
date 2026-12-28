# Expected Output

This guide records current behavior and planned application output separately. `app/src/Main.java` currently prints only a title banner and `Project starter is ready. Implementation pending.` It does not yet display route reports or recommendations.

## Classification already implemented

`TrafficAnalyzer.classify(int)` returns:

| Count | Result |
|---:|---|
| 0–30 | `Low Traffic` |
| 31–70 | `Moderate Traffic` |
| Above 70 | `Heavy Traffic` |

Negative counts throw `IllegalArgumentException`.

## Route selection already implemented

`RouteManager.findLeastCongestedRoute(TrafficData[])` returns the index of the smallest count. If multiple routes share the smallest count, it returns the first one in the array. It does not print a recommendation itself.

## Example expected report (planned Main behavior)

Using the existing documented sample counts:

```text
Route A: 85 vehicles - Heavy Traffic
Route B: 45 vehicles - Moderate Traffic
Route C: 20 vehicles - Low Traffic
Route D: 95 vehicles - Heavy Traffic
Recommended route: Route C (20 vehicles)
```

This is an example of the desired integrated report, not output currently produced by `Main`. A future update cycle should reclassify and recommend from the newly entered counts. The recommendation is based only on the lowest manually reported vehicle count; it does not guarantee a faster journey.
