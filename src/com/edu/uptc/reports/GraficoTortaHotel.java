package com.edu.uptc.reports;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import com.edu.uptc.gui.MainWindow;
import com.edu.uptc.Enums.Enums.RoomType;
import com.edu.uptc.Model.HotelRoom;

import javax.swing.*;
import java.awt.*;

public class GraficoTortaHotel extends JFrame {
	private static final long serialVersionUID = 1L;
	private MainWindow mainWindow;
	
	public GraficoTortaHotel(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
        setTitle("Tipos de Habitaciones");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(true);
        
        crearGraficoTorta();
    }
	
	private void crearGraficoTorta() {
        java.util.List<HotelRoom> rooms = mainWindow.getHotelRoomPersistence().findAll();
        
        // Contar por tipo de habitación
        long simples = rooms.stream().filter(r -> r.getTypeOfRoom() == RoomType.SIMPLE_ROOM).count();
        long dobles = rooms.stream().filter(r -> r.getTypeOfRoom() == RoomType.DOUBLE_ROOM).count();
        long suites = rooms.stream().filter(r -> r.getTypeOfRoom() == RoomType.SUITE_ROOM).count();
        
        DefaultPieDataset<String> dataset = new DefaultPieDataset<String>();
        dataset.setValue("Simples", simples);
        dataset.setValue("Dobles", dobles);
        dataset.setValue("Suites", suites);
        
        JFreeChart chart = ChartFactory.createPieChart(
                "DISTRIBUCIÓN DE TIPOS DE HABITACIÓN",
                dataset,
                true,
                true,
                false
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        chart.getTitle().setPaint(new Color(24, 36, 110));
        chart.getTitle().setFont(new Font("SansSerif", Font.BOLD, 16));
        
        org.jfree.chart.plot.PiePlot plot = (org.jfree.chart.plot.PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setOutlinePaint(Color.GRAY);
        
        plot.setSectionPaint("Simples", new Color(79, 129, 189));
        plot.setSectionPaint("Dobles", new Color(155, 187, 89));
        plot.setSectionPaint("Suites", new Color(192, 80, 77));
        
        ChartPanel panel = new ChartPanel(chart);
        panel.setPreferredSize(new Dimension(780, 550));
        add(panel);
    }
}