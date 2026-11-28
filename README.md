# Waveform viewer

An original JavaFX instrument viewer for a simulated device. Acquire takes another repeatable capture. The device samples at 1 kHz, so one sample interval equals one millisecond. The pulse is six samples wide. Both curves use the same capture. Changing capture length preserves the seed so the first 32 samples are directly comparable.

## Run on the Mac

1. Open the cloned folder in IntelliJ IDEA and import pom.xml as a Maven project.
2. Select an ARM64 JDK 21 for the project and Maven runner. Use IntelliJ's bundled Maven. Allow the first import to download OpenJFX.
3. Run the Maven goal `compile javafx:run` from IntelliJ's Maven tool window. With Maven installed in your shell the equivalent command is `mvn compile javafx:run`.
4. Switch between 256 and 32 samples and press Acquire. Open `src/main/resources/viewer/viewer.fxml` in Scene Builder for the original layout.
5. Create your work branch with `git switch -c feature/filter-settings`. The tag `recording-start` identifies the starter.

The starter draws the raw signal and a fixed nine-sample trailing average. The recording plan is in RECORDING.md.
