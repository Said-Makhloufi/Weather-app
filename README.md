# 🌡️ Weather Monitor Dashboard

> **Real-time IoT weather monitoring application developed during vocational training**

<img width="531" height="402" alt="image" src="https://github.com/user-attachments/assets/41a55084-c2e6-43b2-83ba-c2efa28badf0" />


## 🎯 Overview

This project is a **real-time weather monitoring application** developed during vocational training (*Ausbildung*). 
The application demonstrates a complete IoT solution combining hardware sensors, wireless communication, and desktop GUI programming.

## 🏗️ System Architecture

```mermaid
graph LR
    A[Raspberry Pi + Sensors] --> B[Python Data Collection]
    B --> C[MQTT Broker]
    C --> D[Java GUI Application]
    D --> E[Real-time Dashboard]
```

**Data Flow:**
1. 🔧 **Hardware Layer**: Raspberry Pi with temperature & humidity sensors
2. 📊 **Data Collection**: Python script reads sensor data
3. 📡 **Communication**: MQTT protocol for wireless data transmission  
4. 🖥️ **Visualization**: Java Swing GUI with real-time dashboard

## ✨ Key Features

### 🎨 **Modern GUI Design**
- Anti-aliased graphics and smooth animations
- Responsive layout with nice styling

### 📊 **Dual Visualization System**
- **Custom Semi-circular Gauges**: Display current temperature & humidity values
- **Real-time Line Charts**: Show historical data trends over time
- **Dynamic Color Coding**: Visual alerts when values exceed thresholds

### 🔄 **Real-time Data Processing**
- Automatic updates every 2 seconds
- MQTT-based wireless communication
- Thread-safe GUI updates using Swing EDT

### 📈 **Advanced Features**
- CSV data export capability
- Connection status monitoring

## 🛠️ Tech Stack

### **Languages & Frameworks**
- Java 8+ with Swing GUI
- Python for sensor data collection

### **Libraries & Dependencies**
```xml
<!-- MQTT Communication -->
org.eclipse.paho.client.mqttv3

<!-- Charts & Visualization -->
<artifactId>jfreechart</artifactId>

```

### **Hardware & IoT**
- **Raspberry Pi** (school-provided)
- **DHT22/DHT11** temperature & humidity sensors  
- **MQTT Protocol** for IoT communication
- **Public Broker**: `tcp://broker.emqx.io:1883`

## 📁 Project Structure

```
📦 weatherMonitorAppPackage/
├── 📄 WeatherMonitorApp.java          # Main application entry point
├── 🎨 WeatherMonitorAppGui.java       # GUI implementation & custom components
├── 📁 Picture/
    └── 🖼️ weatherLogo.png             # Application icon
```

## 🚀 Quick Start

### Prerequisites
- ☕ Java 8 or higher
- 🥧 Raspberry Pi with sensors (for data collection)
- 📡 Internet connection for MQTT broker

### Installation

1. **Clone and compile**
   ```bash
   # Compile with dependencies
   javac -cp "lib/*" weatherMonitorAppPackage/*.java
   ```

2. **Run application**  
   ```bash
   # Start the weather dashboard
   java -cp ".:lib/*" weatherMonitorAppPackage.WeatherMonitorApp
   ```

3. **Configure MQTT** 
   ```java
   // Default configuration in WeatherMonitorApp.java
   String broker = "tcp://broker.emqx.io:1883"; 
   String topic = "sensor/temperature";
   ```

### 📊 Data Format
```json
// MQTT payload format
"25.5,45.2"
 ↑    ↑
temp  humidity
```

## 🎛️ Hardware Setup

> **Educational Project Context**: Hardware components were provided by vocational school

### 🔧 Components Used
- **Raspberry Pi** - Main processing unit
- **DHT22/DHT11 Sensor** - Temperature & humidity measurement  
- **Breadboard & Wires** - Connections
- **Python Runtime** - Data collection script

### 📡 Data Flow Process
```mermaid
sequenceDiagram
    participant S as Sensors
    participant R as Raspberry Pi
    participant M as MQTT Broker  
    participant J as Java GUI
    
    S->>R: Read temp & humidity
    R->>M: Publish via Python
    M->>J: Subscribe & receive data
    J->>J: Update dashboard
```

## 💻 Application Features

### 🎨 **Modern Dashboard Interface**
- **Dark Theme Design** with gradient backgrounds
- **German Localization** - "Wetter-Dashboard in Echtzeit"
- **Professional Typography** using Roboto fonts
- **Responsive Grid Layout** for optimal viewing

### 📊 **Data Visualization**
| Component | Description | Alerts |
|-----------|-------------|--------|
| **Temperature Gauge** | Semi-circular display (0-50°C) | 🔴 Red if >30°C |
| **Humidity Gauge** | Semi-circular display (0-100%) | 🔴 Red if >60% |
| **Line Charts** | Historical trend visualization | Real-time updates |
| **Status Indicator** | Connection status monitoring | 🟢 Green = OK |

### ⚙️ **Technical Features**
- ✅ Thread-safe GUI updates using SwingUtilities
- ✅ Custom Swing components with anti-aliasing
- ✅ CSV export functionality (commented out)
- ✅ Automatic reconnection handling
- ✅ Dynamic color-coded alerts

## 🏛️ Architecture & Design Patterns

### 📋 **Class Overview**
```java
WeatherMonitorApp.java          // 🚀 Main entry point & MQTT client setup
WeatherMonitorAppGui.java       // 🎨 GUI implementation & event handling  
├── GaugePanel                  // 📊 Custom Swing component for gauges
└── Chart Integration           // 📈 JFreeChart line graphs
```

### 🎯 **Design Patterns Implemented**
- **📡 Observer Pattern** - MQTT callback system for real-time data
- **🎨 Custom Components** - Reusable gauge panels with dynamic styling

### 📊 **Data Processing Pipeline**
1. **Sensor Reading** → Raw temperature & humidity data
2. **Data Parsing** → Clean numeric values using regex  
3. **MQTT Publishing** → Wireless transmission to broker
4. **GUI Updates** → Thread-safe real-time visualization

## 🎓 Educational Context

> **Vocational Training Project** (*Ausbildungsprojekt*)

This application was developed as part of vocational training, demonstrating:

### 🔍 **Learning Objectives Achieved**
- **IoT Fundamentals** - Understanding sensor-to-cloud data pipelines
- **Protocol Implementation** - MQTT publish/subscribe messaging
- **GUI Development** -  Desktop application design  
- **Real-time Systems** - Handling live data streams and updates
- **Hardware Integration** - Connecting software with physical devices

### 🎯 **Skills Demonstrated**
- Cross-platform Java development
- Custom UI component creation
- Network protocol implementation  
- Hardware-software integration
- Professional code documentation

---

<div align="center">

**🎓 Developed during Vocational Training**  
*A practical demonstration of IoT integration with Java GUI programming*

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=flat-square&logo=github&logoColor=white)](https://github.com)
[![Java](https://img.shields.io/badge/Made%20with-Java-ED8B00?style=flat-square&logo=java&logoColor=white)](https://www.java.com/)

</div>
