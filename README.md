# SmartCalc

Evaluate scientific expressions with explicit precedence, angle units and a browsable history.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/smartcalc-android-app/releases/tag/lab-1) · [Build instructions](#build-and-install) · [Lab exercise](#lab-exercise)

## How it works

Reverse Polish notation places each operator after its operands. A stack holds intermediate values until the operation consumes them.

\`\`\`mermaid
flowchart TD
    A["Keypad and angle mode"] -->|User input| B["Tokenizer and precedence parser"]
    B -->|Process| C["Reverse Polish stack evaluator"]
    C -->|Render or dispatch| D["Result and HistoryAdapter"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
\`\`\`

## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | \`com.lab.smartcalc\` | 24 | 36.1 | [Java](app/src/main/java) |

\`\`\`sh
git clone https://github.com/YeshwanthRajSelvaraj/smartcalc-android-app.git
cd smartcalc-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
\`\`\`

On Windows use \`gradlew.bat\` instead of \`./gradlew\`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## Lab exercise

Compare 2+3×4 with (2+3)×4. Expect 14 and 20. In degrees, sin(30) should be 0.5. Floating point results have finite precision.

### Evaluation

Record the Android API level, permissions, inputs, expected result and observed result. Repeat after restarting the activity. Distinguish a denied permission or unavailable sensor from a computation error. Gradle reports NO-SOURCE when a module has no unit tests.

### Source provenance

Reconstructed from the supplied Android lab APK using its Java bytecode and layout resources. Build files and manifest were recreated. Styling and implementation details can differ from the original APK.

The stack evaluator was rewritten. [Regression tests](app/src/test/java/com/lab/smartcalc/EvaluatorTest.java) cover precedence, angle units and invalid expressions.

The exercise follows the problem, implementation and evaluation format of the 24CYS284 Android Application Development mid-semester and end-semester lab materials. Debug builds are for testing.
