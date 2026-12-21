# TRAFFIX — Test Cases

Record the actual program output after implementation.

| Case | Route counts (A, B, C, D) | Expected classification | Expected recommendation |
|---|---|---|---|
| 1 | 85, 45, 20, 95 | Heavy, Moderate, Low, Heavy | C |
| 2 | 10, 25, 31, 75 | Low, Low, Moderate, Heavy | A |
| 3 | 71, 70, 30, 0 | Heavy, Moderate, Low, Low | D |
| 4 | 0, 0, 20, 30 | Low, Low, Low, Low | A (first route in a tie, per current starter implementation) |

## Input validation tests
- Negative vehicle count.
- Alphabetic input instead of a number.
- Empty input.
- Two routes with identical minimum counts.
- Updated traffic counts after the first recommendation.
