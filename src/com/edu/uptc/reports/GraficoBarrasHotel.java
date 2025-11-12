package com.edu.uptc.reports;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import com.edu.uptc.gui.MainWindow;
import com.edu.uptc.Model.HotelRoom;
import com.edu.uptc.Enums.Enums.RoomStatus;
import javax.swing.*;
import java.awt.*;

public class GraficoBarrasHotel extends JFrame {
	private static final long serialVersionUID = 1L;
	private MainWindow mainWindow;
	
	public GraficoBarrasHotel(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
        setTitle("Estadísticas de Habitaciones");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        
        crearGraficoBarras();
    }
	
	private void crearGraficoBarras() {
        java.util.List<HotelRoom> rooms = mainWindow.getHotelRoomPersistence().findAll();
        
        // Contar habitaciones por estado
        long disponibles = rooms.stream().filter(r -> r.getStatus() == RoomStatus.AVAILABLE).count();
        long ocupadas = rooms.stream().filter(r -> r.getStatus() == RoomStatus.BUSY).count();
        
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(rooms.size(), "Habitaciones", "Total");
        dataset.addValue(disponibles, "Habitaciones", "Disponibles");
        dataset.addValue(ocupadas, "Habitaciones", "Ocupadas");
        
        JFreeChart chart = ChartFactory.createBarChart(
                "ESTADO DE HABITACIONES",
                "Estado",
                "Cantidad",
                dataset
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        chart.getTitle().setPaint(new Color(24, 36, 110));
        chart.getTitle().setFont(new Font("SansSerif", Font.BOLD, 16));
        
        org.jfree.chart.plot.CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.GRAY);
        
        org.jfree.chart.renderer.category.BarRenderer renderer = (org.jfree.chart.renderer.category.BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, new Color(79, 129, 189));
        
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new Dimension(780, 550));
        add(panel);
    }
}