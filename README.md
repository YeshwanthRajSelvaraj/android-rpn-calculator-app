# SmartCalc

Evaluate scientific expressions with explicit precedence, angle units and a browsable history.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/android-rpn-calculator-app/releases/tag/lab-1) &middot; [Architecture](#end-to-end-architecture) &middot; [Tech stack](#tech-stack) &middot; [Build and install](#build-and-install)

## End-to-End Architecture

Reverse Polish notation places each operator after its operands. A stack holds intermediate values until the operation consumes them.

```mermaid
flowchart LR
    subgraph UI["Presentation Layer"]
        KP["Scientific Keypad & DEG/RAD"]
        Hist["HistoryAdapter (RecyclerView)"]
    end
    subgraph Engine["Evaluator Pipeline"]
        Tok["Expression Tokenizer"]
        RPN["Infix-to-RPN Converter"]
        Eval["Stack Evaluator"]
    end
    KP --> Tok --> RPN --> Eval --> Hist
```

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | XML + Material Components + RecyclerView |
| **Core APIs & Libraries** | Custom Tokenizer, Shunting-Yard / RPN Stack Evaluator, DEG/RAD Math, JUnit 4 |
| **Build System** | Gradle Kotlin DSL + JDK 21 |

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


## Build and Install

Use **JDK 21**, Android Studio, and an Android SDK with the target platform installed. Gradle downloads dependencies automatically on the first build, and no API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| `app` | `com.lab.smartcalc` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/android-rpn-calculator-app.git
cd android-rpn-calculator-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Connect a physical device or boot an emulator before running `adb`.

## End-to-End Verification

Compare 2+3×4 with (2+3)×4. Expect 14 and 20. In degrees, sin(30) should be 0.5. Floating point results have finite precision.

### Verification Checklist

- Record the Android API level, granted runtime permissions, test inputs, expected outcome, and observed behavior.
- Restart the activity or process to confirm state persistence where applicable.
- Distinguish denied permissions or unavailable emulator sensors from application logic errors.

### Source Provenance

Reconstructed from the standalone Android APK using its bytecode and layout resources, with Gradle build files and manifests recreated cleanly.

The stack evaluator includes [regression tests](app/src/test/java/com/lab/smartcalc/EvaluatorTest.java) covering operator precedence, angle units, and invalid expressions.

Debug builds are provided for local testing and verification.

---

If you find this project useful, please consider giving it a ⭐ star!
