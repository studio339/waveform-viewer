# Waveform viewer

A JavaFX viewer for simulated device captures. Compare the raw signal with its nine-sample moving average. Select 32 or 256 samples, then press Acquire to generate another capture.

## Run in IntelliJ IDEA

Open the project folder and import pom.xml as a Maven project. Select JDK 21 for the project and Maven runner. Run the Maven goal `compile javafx:run`.

The main screen layout is in `src/main/resources/viewer/viewer.fxml`.
