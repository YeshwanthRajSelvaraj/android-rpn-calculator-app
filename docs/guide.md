## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![UniqueCalculator annotated](docs/UniqueCalculator-annotated.png) | ![UniqueCalculator result](docs/UniqueCalculator-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | Expression & Result | Displays the infix expression, angle mode (DEG/RAD), and evaluated output. |
| **2** | Scientific Keypad | Feeds numbers, functions, and operators to the RPN stack evaluator. |
| **3** | Evaluate Expression | Converts infix tokens to Reverse Polish Notation and computes the result. |

