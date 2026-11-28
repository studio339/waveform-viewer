package viewer;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ChoiceBox;

public class ViewerController {
    @FXML private LineChart<Number, Number> chart;
    @FXML private ChoiceBox<Integer> length;
    private long seed = 42;

    @FXML private void initialize() {
        length.getItems().setAll(256, 32);
        length.setValue(256);
        length.setOnAction(event -> render());
        render();
    }

    @FXML private void nextCapture() {
        seed++;
        render();
    }

    private void render() {
        double[] raw = Signal.capture(length.getValue(), seed);
        var filtered = Signal.movingAverage(raw, 9);
        chart.getData().clear();
        chart.getData().add(series("Raw", raw));
        chart.getData().add(series("9-sample average", filtered));
    }

    private XYChart.Series<Number, Number> series(String name, double[] values) {
        var trace = new XYChart.Series<Number, Number>();
        trace.setName(name);
        for (int i = 0; i < values.length; i++) {
            trace.getData().add(new XYChart.Data<>(i, values[i]));
        }
        return trace;
    }
}
