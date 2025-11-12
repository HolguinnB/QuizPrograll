package com.edu.uptc.reports;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import com.edu.uptc.gui.MainWindow;
import com.edu.uptc.Model.RoomReservation;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GraficoLineaHotel extends JFrame {
	private static final long serialVersionUID = 1L;
	private MainWindow mainWindow;
	
	public GraficoLineaHotel(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
        setTitle("Reservas por Mes");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        
        crearGraficoLinea();
    }
	
	private void crearGraficoLinea() {
        List<RoomReservation> reservations = mainWindow.getReservationPersistence().findAll();
        
        // Contar reservas por mes
        int[] reservasPorMes = new int[12];
        for (RoomReservation reservation : reservations) {
            int mes = reservation.getEntryDate().getMonthValue() - 1;
            reservasPorMes[mes]++;
        }
        
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        String[] meses = {"Ene", "Feb", "Mar", "Abr", "May", "Jun", "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"};
        
        for (int i = 0; i < meses.length; i++) {
            dataset.addValue(reservasPorMes[i], "Reservas", meses[i]);
        }
        
        JFreeChart chart = ChartFactory.createLineChart(
                "RESERVAS POR MES",
                "Mes",
                "Número de Reservas",
                dataset
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        chart.getTitle().setPaint(new Color(24, 36, 110));
        chart.getTitle().setFont(new Font("SansSerif", Font.BOLD, 16));
        
        org.jfree.chart.plot.CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.GRAY);
        
        org.jfree.chart.renderer.category.LineAndShapeRenderer renderer = 
            (org.jfree.chart.renderer.category.LineAndShapeRenderer) plot.getRenderer();
        
        renderer.setSeriesPaint(0, new Color(79, 129, 189));
        renderer.setSeriesStroke(0, new BasicStroke(2.5f));
        
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new Dimension(780, 550));
        add(panel);
    }
}