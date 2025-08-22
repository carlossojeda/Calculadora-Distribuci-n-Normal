import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.ui.ApplicationFrame;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.awt.*;
import java.util.function.DoubleUnaryOperator;

public class DistributionNormalGrafica extends ApplicationFrame {

    public DistributionNormalGrafica(String title, double mu, double sigma, double x1, double x2) {
        super(title);

        // Función densidad
        DoubleUnaryOperator pdf = x -> (1 / (sigma * Math.sqrt(2 * Math.PI))) *
                Math.exp(-0.5 * Math.pow((x - mu) / sigma, 2));

        // Datos de la curva
        XYSeries series = new XYSeries("Normal Distribution");
        for (double x = mu - 4 * sigma; x <= mu + 4 * sigma; x += 0.1) {
            series.add(x, pdf.applyAsDouble(x));
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(series);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Distribución Normal",
                "x",
                "f(x)",
                dataset
        );

        // --- sombrear el área ---
        XYPlot plot = chart.getXYPlot();
        double step = 0.1;
        XYSeries area = new XYSeries("Área");

        for (double x = x1; x <= x2; x += step) {
            area.add(x, pdf.applyAsDouble(x));
        }
        area.add(x2, 0);
        area.add(x1, 0);

        XYSeriesCollection shadedDataset = new XYSeriesCollection(area);
        plot.setDataset(1, shadedDataset);

        plot.setRenderer(1, new org.jfree.chart.renderer.xy.XYAreaRenderer());
        plot.getRenderer(1).setSeriesPaint(0, new Color(0, 0, 255, 64)); // azul transparente

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(800, 600));
        setContentPane(chartPanel);
    }

    public static void show(double mu, double sigma, double x1, double x2) {
        DistributionNormalGrafica demo = new DistributionNormalGrafica("Normal Distribution", mu, sigma, x1, x2);
        demo.pack();
        demo.setVisible(true);
    }
}
