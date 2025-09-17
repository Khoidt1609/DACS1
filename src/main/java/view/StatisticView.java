package view;

import dao.StatisticDAO;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

public class StatisticView {

    private JFrame frame;
    private JPanel panelNgay, panelThang, panelNam;

//    public static void main(String[] args) {
//        EventQueue.invokeLater(() -> {
//            try {
//                StatisticView window = new StatisticView();
//                window.frame.setVisible(true);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
//    }

    public StatisticView() {
        initialize();
    }
    public void showWindow() {
    	frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 1083, 700);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblthongke = new JLabel("Thống Kê Doanh Thu");
        lblthongke.setBounds(10, 30, 438, 27);
        lblthongke.setHorizontalAlignment(SwingConstants.CENTER);
        lblthongke.setFont(new Font("Tahoma", Font.BOLD, 22));
        frame.getContentPane().add(lblthongke);

        JLabel lblNewLabel = new JLabel("Thống Kê Theo");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblNewLabel.setBounds(32, 74, 115, 27);
        frame.getContentPane().add(lblNewLabel);

        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.setModel(new DefaultComboBoxModel<>(new String[] { "Ngày", "Tháng", "Năm" }));
        comboBox.setFont(new Font("Tahoma", Font.PLAIN, 15));
        comboBox.setBounds(157, 75, 91, 24);
        frame.getContentPane().add(comboBox);

        JPanel panel = new JPanel();
        panel.setBounds(32, 111, 1011, 507);
        frame.getContentPane().add(panel);
        panel.setLayout(new CardLayout(0, 0));

        // Tạo các panel con
        panelNgay = new JPanel();
        panelNgay.setLayout(null);
        panel.add(panelNgay, "ngày");

        panelThang = new JPanel();
        panelThang.setLayout(null);
        panel.add(panelThang, "tháng");

        panelNam = new JPanel();
        panelNam.setLayout(null);
        panel.add(panelNam, "năm");
     
        comboBox.addActionListener(e -> {
            String selected = comboBox.getSelectedItem().toString().toLowerCase();
            CardLayout cl = (CardLayout) (panel.getLayout());
            cl.show(panel, selected);

            if (selected.equals("ngày")) {
                createDayChart(panelNgay);
            } else if (selected.equals("tháng")) {
                createMonthChart(panelThang);
            } else if (selected.equals("năm")) {
                createYearChart(panelNam);
            }
        });
   
        createDayChart(panelNgay);
        comboBox.setSelectedIndex(0); 
    }

    private void createDayChart(JPanel targetPanel) {
        StatisticDAO statisticDAO = new StatisticDAO();
        Map<String, Double> revenueByDays = statisticDAO.getRevenueByDay();

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Double> entry : revenueByDays.entrySet()) {
            dataset.addValue(entry.getValue(), "Doanh thu", entry.getKey());
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Doanh thu theo Ngày",
                "Ngày",
                "Doanh thu",
                dataset
        );

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setBounds(0, 0, 1000, 507);

        targetPanel.removeAll();
        targetPanel.add(chartPanel);
        targetPanel.revalidate();
        targetPanel.repaint();
    }

    private void createMonthChart(JPanel targetPanel) {
        StatisticDAO statisticDAO = new StatisticDAO();
        Map<String, Double> revenueByMonths = statisticDAO.getRevenueByMonth();

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Double> entry : revenueByMonths.entrySet()) {
            dataset.addValue(entry.getValue(), "Doanh thu", entry.getKey());
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Doanh thu theo Tháng",
                "Tháng",
                "Doanh thu",
                dataset
        );

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setBounds(0, 0, 1000, 507);

        targetPanel.removeAll();
        targetPanel.add(chartPanel);
        targetPanel.revalidate();
        targetPanel.repaint();
    }

    private void createYearChart(JPanel targetPanel) {
        StatisticDAO statisticDAO = new StatisticDAO();
        Map<String, Double> revenueByYears = statisticDAO.getRevenueByYear();

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Double> entry : revenueByYears.entrySet()) {
            dataset.addValue(entry.getValue(), "Doanh thu", entry.getKey());
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Doanh thu theo Năm",
                "Năm",
                "Doanh thu",
                dataset
        );

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setBounds(0, 0, 1000, 507);

        targetPanel.removeAll();
        targetPanel.add(chartPanel);
        targetPanel.revalidate();
        targetPanel.repaint();
    }
}