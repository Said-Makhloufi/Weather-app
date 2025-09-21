package weatherMonitorAppPackage;

import java.awt.Color;
import static java.lang.System.exit;
import org.eclipse.paho.client.mqttv3.*;

public class WeatherMonitorApp {

    public static void main(String[] args) {
        // Create and show the GUI
        WeatherMonitorAppGui weatherMonitorAppGui = new WeatherMonitorAppGui();
        weatherMonitorAppGui.setVisible(true);

        // Start the MQTT client
        String broker = "tcp://broker.emqx.io:1883"; 
        String clientId = "JavaClient";
        MqttClient client = null;

        try {
            client = new MqttClient(broker, clientId);
            client.connect();
            client.subscribe("sensor/temperature", (topic, message) -> {
                String payload = new String(message.getPayload());
                String[] data = payload.split(",");

                // Assuming the payload is in the format: "temperature,humidity"
                if (data.length == 2) {
                    String tempString = data[0].trim().replaceAll("[^\\d.-]", "");
                    String humidityString = data[1].trim().replaceAll("[^\\d.-]", "");

                    // Update the weather data in the GUI
                    weatherMonitorAppGui.updateWeatherData(tempString, humidityString);
                }
            });
        } catch (MqttException e) {
            e.printStackTrace();
            exit(0);
        }
    }
    
}
