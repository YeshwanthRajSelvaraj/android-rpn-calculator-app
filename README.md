# SmartCalc

Evaluate scientific expressions with explicit precedence, angle units and a browsable history.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/smartcalc-android-app/releases/tag/lab-1) &middot; [Build instructions](#build-and-install) &middot; [End-to-end verification](#end-to-end-verification)

## End-to-End Architecture

Reverse Polish notation places each operator after its operands. A stack holds intermediate values until the operation consumes them.

```mermaid
flowchart TD
    A["Keypad and angle mode"] -->|User Input / Trigger| B["Tokenizer and precedence parser"]
    B -->|Validation & Processing| C["Reverse Polish stack evaluator"]
    C -->|Persistence / System Output| D["Result and HistoryAdapter"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
```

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


## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | `com.lab.smartcalc` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/smartcalc-android-app.git
cd smartcalc-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## End-to-End Verification

Compare 2+3×4 with (2+3)×4. Expect 14 and 20. In degrees, sin(30) should be 0.5. Floating point results have finite precision.

### Verification Checklist

Record the Android API level, granted permissions, test inputs, expected result, and observed result. Repeat after restarting the activity to confirm state persistence. Distinguish a denied permission or unavailable sensor from a logic error. Gradle reports `NO-SOURCE` when a module has no unit tests.

### Source Provenance

Reconstructed from the standalone Android APK using its Java bytecode and layout resources, with build files and manifest recreated cleanly.

The stack evaluator includes [regression tests](app/src/test/java/com/lab/smartcalc/EvaluatorTest.java) covering operator precedence, angle units, and invalid expressions.

Debug builds are provided for local testing and verification.
