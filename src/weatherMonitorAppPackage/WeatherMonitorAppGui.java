package weatherMonitorAppPackage;

import org.eclipse.paho.client.mqttv3.*;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import javax.imageio.ImageIO;



public class WeatherMonitorAppGui extends javax.swing.JFrame {

    private GaugePanel tempGauge;
    private GaugePanel humidityGauge;
    private DefaultCategoryDataset temperatureDataset;
    private DefaultCategoryDataset humidityDataset;
    private JLabel statusLabel;

    public WeatherMonitorAppGui() {
        setTitle("Wetter-Dashboard in Echtzeit");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);  // Center the window
        
        // Load and set the logo
        setAppIcon();

        // Main panel with padding and gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int width = getWidth();
                int height = getHeight();
                Color color1 = new Color(34, 34, 45);  // Dark color
                Color color2 = new Color(45, 45, 58);  // Slightly lighter
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, width, height);
            }
        };
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JLabel headerLabel = new JLabel("Wetter-Dashboard in Echtzeit", JLabel.CENTER);
        headerLabel.setFont(new Font("Roboto", Font.BOLD, 28));
        headerLabel.setForeground(Color.WHITE);
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        // Central Panel with Custom Gauges and Charts
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        centerPanel.setOpaque(false);

        // Custom Gauges
        tempGauge = new GaugePanel("Temperatur", 50, "°C", Color.CYAN);
        humidityGauge = new GaugePanel("Humidity", 100, "%", Color.YELLOW);

        // Temperature Chart
        temperatureDataset = new DefaultCategoryDataset();
        JFreeChart tempChart = createChart(temperatureDataset, "Temperatur", "Time", "°C");
        ChartPanel tempChartPanel = new ChartPanel(tempChart);

        // Humidity Chart
        humidityDataset = new DefaultCategoryDataset();
        JFreeChart humidityChart = createChart(humidityDataset, "Luftfeuchtigkeit", "Time", "%");
        ChartPanel humidityChartPanel = new ChartPanel(humidityChart);

        // Add everything to the panel
        centerPanel.add(tempChartPanel);
        centerPanel.add(humidityChartPanel);
        centerPanel.add(tempGauge);
        centerPanel.add(humidityGauge);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Footer with information
        JLabel footerLabel = new JLabel("Datenaktualisierung alle 2 Sekunden", JLabel.CENTER);
        footerLabel.setFont(new Font("Roboto", Font.PLAIN, 12));
        footerLabel.setForeground(Color.LIGHT_GRAY);
        mainPanel.add(footerLabel, BorderLayout.SOUTH);
        
        
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setOpaque(false);

        // Status message
        statusLabel = new JLabel("Verbindungsstatus: OK", JLabel.CENTER);
        statusLabel.setFont(new Font("Roboto", Font.PLAIN, 14));
        statusLabel.setForeground(Color.GREEN); // Default status in green
        footerPanel.add(statusLabel, BorderLayout.NORTH);



        // Set the main panel and make the frame visible
        add(mainPanel);
        setVisible(true);
    }

    
    private void setAppIcon() {
        try {
            // Load the original image
            BufferedImage originalImage = ImageIO.read(getClass().getResource("/weatherMonitorAppPackage/Picture/weatherLogo.png"));

            // Scale the image (e.g., to 100x100 pixels)
            Image scaledImage = originalImage.getScaledInstance(500, 500, Image.SCALE_SMOOTH);

            // Create an ImageIcon from the scaled image
            ImageIcon logo = new ImageIcon(scaledImage);

            // Set the icon image for the JFrame
            setIconImage(logo.getImage());
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Bild nicht korrekt geladen");
        }
    }
    
    
    
    public void updateWeatherData(String temperature, String humidity) {
        
        SwingUtilities.invokeLater(() -> {
            double tempValue = Double.parseDouble(temperature);
            double humValue = Double.parseDouble(humidity);

            // Update the datasets for charts
            Date now = new Date(); // use current time for the x-axis
            temperatureDataset.addValue(tempValue, "Temperatur", now);
            humidityDataset.addValue(humValue, "Luftfeuchtigkeit", now);

            // Update the gauges
            tempGauge.updateValue((int) tempValue);
            humidityGauge.updateValue((int) humValue);
            
            updateGauges(tempValue, humValue);

//            // Save the data to a CSV file
//            saveDataToCSV(now, tempValue, humValue);
            
            
        });
    }
    private void updateGauges(double temperature, double humidity) {
        if (temperature > 30) {
            tempGauge.setColor(Color.RED);
        } else {
            tempGauge.setColor(Color.CYAN);
        }

        if (humidity > 60) {
            humidityGauge.setColor(Color.RED);
        } else {
            humidityGauge.setColor(Color.YELLOW);
        }

        tempGauge.updateValue((int) temperature);
        humidityGauge.updateValue((int) humidity);
    }
    

    private void saveDataToCSV(Date now, double temperature, double humidity) {
        // Get the desktop directory for the current user
        String desktopPath = System.getProperty("user.home") + "\\OneDrive\\Bureau"; // For Windows and macOS
       
        String folderPath = desktopPath + "\\weather_app"; // Target folder
        String filePath = folderPath + "\\weather.csv"; // Target CSV file

        File folder = new File(folderPath);
        File csvFile = new File(filePath);

        try {
            // Create the folder if it doesn't exist
            if (!folder.exists()) {
                if (folder.mkdir()) {
                    //System.out.println("Folder 'weather_app' created on the desktop.");
                } else {
                    //System.out.println("Failed to create folder 'weather_app'.");
                    return; // Exit the function if folder creation failed
                }
            }

            // Check if the CSV file already exists
            boolean fileExists = csvFile.exists();

            // Create and write to the CSV file
            try (FileWriter csvWriter = new FileWriter(csvFile, true)) {
                // If the file doesn't exist, write the header
                if (!fileExists) {
                    csvWriter.append("Temperatur;Luftfeuchtigkeit;Date\n");
                }

                // Append the new row of data
                csvWriter.append(String.valueOf(temperature))
                         .append(";")
                         .append(String.valueOf(humidity))
                         .append(";")
                         .append(now.toString())
                         .append("\n");
            }

            System.out.println("Data saved successfully to: " + filePath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private JFreeChart createChart(DefaultCategoryDataset dataset, String title, String categoryAxisLabel, String valueAxisLabel) {
    JFreeChart chart = ChartFactory.createLineChart(
        title, 
        categoryAxisLabel, 
        valueAxisLabel, 
        dataset, 
        PlotOrientation.VERTICAL, 
        false, 
        true, 
        false
    );

    // Set specific ranges for the axes
    if (title.equals("Temperatur")) {
        chart.getCategoryPlot().getRangeAxis().setRange(0, 50); // Set y-axis range for temperature
    } else if (title.equals("Luftfeuchtigkeit")) {
        chart.getCategoryPlot().getRangeAxis().setRange(0, 100); // Set y-axis range for humidity
    }

    return chart;
}

    public static void main(String[] args) {
        WeatherMonitorAppGui app = new WeatherMonitorAppGui();
        String broker = "tcp://broker.emqx.io:1883"; 
        String clientId = "JavaClient";
        MqttClient client = null;

        try {
            client = new MqttClient(broker, clientId);
            client.connect();
            client.subscribe("sensor/temperature", (topic, message) -> {
                String payload = new String(message.getPayload());
                String[] data = payload.split(",");

                String tempString = data[0].trim().replaceAll("[^\\d.-]", "");
                String humidityString = data[1].trim().replaceAll("[^\\d.-]", "");

                double temperature = Double.parseDouble(tempString);
                double humidity = Double.parseDouble(humidityString);

                // Update the weather data
                app.updateWeatherData(String.valueOf(temperature), String.valueOf(humidity));
            });
        } catch (MqttException e) {
            e.printStackTrace();
        }
    }

    // Custom Gauge Class (Semi-circular)
    class GaugePanel extends JPanel {
        private int value;
        private int maxValue;
        private String unit;
        private String label;
        private Color color;

        public GaugePanel(String label, int maxValue, String unit, Color color) {
            this.label = label;
            this.maxValue = maxValue;
            this.unit = unit;
            this.color = color;
            this.value = 0;
            setPreferredSize(new Dimension(250, 150));  // Modified to fit a semi-circular display
            setOpaque(false);
        }

        public void updateValue(int value) {
            this.value = value;
            repaint();
        }
        public void setColor(Color color) {
            this.color = color;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;

            int width = getWidth();
            int height = getHeight();

            // Anti-aliasing for smooth edges
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Draw outer semi-circle
            g2.setColor(Color.DARK_GRAY);
            g2.fillArc(10, 10, width - 20, height * 2 - 20, 0, 180);

            // Draw gauge arc
            g2.setColor(color);
            int angle = (int) (180 * ((double) value / maxValue));
            g2.setStroke(new BasicStroke(10));
            g2.draw(new Arc2D.Double(20, 20, width - 40, height * 2 - 40, 0, angle, Arc2D.OPEN));

            // Draw the value in the center
            g2.setFont(new Font("Roboto", Font.BOLD, 36));
            g2.setColor(Color.WHITE);
            String valueText = value + " " + unit;
            int stringWidth = g2.getFontMetrics().stringWidth(valueText);
            g2.drawString(valueText, (width - stringWidth) / 2, height - 20);

            // Draw the label below the gauge
            g2.setFont(new Font("Roboto", Font.PLAIN, 16));
            g2.setColor(Color.LIGHT_GRAY);
            int labelWidth = g2.getFontMetrics().stringWidth(label);
            g2.drawString(label, (width - labelWidth) / 2, height + 20);
        }
    }
    void updateStatus(String message, Color color) {
    SwingUtilities.invokeLater(() -> {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
    });
    }
    
    


@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

}

