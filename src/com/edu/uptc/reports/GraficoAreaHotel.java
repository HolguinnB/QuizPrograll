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
import java.util.List;

public class GraficoAreaHotel extends JFrame {
	private static final long serialVersionUID = 1L;
	private MainWindow mainWindow;
	
	public GraficoAreaHotel(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
        setTitle("Ocupación por Tipo");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        
        crearGraficoArea();
    }
	
	private void crearGraficoArea() {
        List<HotelRoom> rooms = mainWindow.getHotelRoomPersistence().findAll();
        
        // Contar ocupación por tipo
        long simplesTotal = rooms.stream().filter(r -> r.getTypeOfRoom().toString().contains("SIMPLE")).count();
        long simplesOcupadas = rooms.stream().filter(r -> r.getTypeOfRoom().toString().contains("SIMPLE") && r.getStatus() == RoomStatus.BUSY).count();
        
        long doblesTotal = rooms.stream().filter(r -> r.getTypeOfRoom().toString().contains("DOUBLE")).count();
        long doblesOcupadas = rooms.stream().filter(r -> r.getTypeOfRoom().toString().contains("DOUBLE") && r.getStatus() == RoomStatus.BUSY).count();
        
        long suitesTotal = rooms.stream().filter(r -> r.getTypeOfRoom().toString().contains("SUITE")).count();
        long suitesOcupadas = rooms.stream().filter(r -> r.getTypeOfRoom().toString().contains("SUITE") && r.getStatus() == RoomStatus.BUSY).count();
        
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        dataset.addValue(simplesOcupadas, "Ocupadas", "Simples");
        dataset.addValue(simplesTotal - simplesOcupadas, "Disponibles", "Simples");
        
        dataset.addValue(doblesOcupadas, "Ocupadas", "Dobles");
        dataset.addValue(doblesTotal - doblesOcupadas, "Disponibles", "Dobles");
        
        dataset.addValue(suitesOcupadas, "Ocupadas", "Suites");
        dataset.addValue(suitesTotal - suitesOcupadas, "Disponibles", "Suites");
        
        JFreeChart chart = ChartFactory.createAreaChart(
                "OCUPACIÓN POR TIPO DE HABITACIÓN",
                "Tipo de Habitación",
                "Cantidad",
                dataset
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        chart.getTitle().setPaint(new Color(24, 36, 110));
        chart.getTitle().setFont(new Font("SansSerif", Font.BOLD, 16));
        
        org.jfree.chart.plot.CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.GRAY);
        
        org.jfree.chart.renderer.category.AreaRenderer renderer = 
            (org.jfree.chart.renderer.category.AreaRenderer) plot.getRenderer();
        
        renderer.setSeriesPaint(0, new Color(192, 80, 77, 150));   // Ocupadas - Rojo
        renderer.setSeriesPaint(1, new Color(155, 187, 89, 150));  // Disponibles - Verde
        
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new Dimension(780, 550));
        add(panel);
    }
}