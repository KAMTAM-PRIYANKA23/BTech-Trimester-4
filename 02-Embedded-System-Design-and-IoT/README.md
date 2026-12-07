<div align="center">

# Embedded System Design and IoT

**Embedded Computing · Hardware-Software Integration · Connected Systems**

![Embedded Systems](https://img.shields.io/badge/Embedded-Systems-00979D?style=for-the-badge)
![IoT](https://img.shields.io/badge/Internet_of_Things-2563EB?style=for-the-badge)

[Portfolio Home](../README.md)

</div>

---

## 📖 Subject Overview

Embedded systems combine dedicated hardware and software to perform specific tasks. IoT extends these systems through network connectivity, enabling remote monitoring, data exchange and device control.

## 🧠 Core Technical Concepts

| Concept | Technical Significance |
|---|---|
| Microcontrollers | Execute dedicated control logic |
| Sensors | Convert physical conditions into measurable signals |
| Actuators | Translate control commands into physical actions |
| Embedded Software | Processes inputs and controls hardware behavior |
| Communication | Enables data exchange between connected devices |
| IoT Architecture | Integrates devices, networks and applications |
| Real-Time Systems | Execute operations within timing constraints |
| Power Management | Supports energy-efficient device operation |

## 🏗️ Conceptual IoT Architecture

```mermaid
flowchart LR
    A["Sensors"] --> B["Microcontroller"]
    B --> C["Communication Network"]
    C --> D["Application / Cloud"]
    D --> E["Monitoring & Control"]
    E --> B
    B --> F["Actuators"]
```

Sensors collect environmental data, embedded software processes it, and communication networks connect the device to monitoring or control applications.

This diagram represents a general IoT architecture, not a verified project implementation.

## 🎯 Engineering Focus

- Hardware-software interaction and peripheral control.
- Sensor data acquisition and processing.
- Connected device communication.
- Timing, reliability and resource constraints.

## 📚 Technical References

[Arduino](https://docs.arduino.cc/) · [FreeRTOS](https://www.freertos.org/) · [MQTT](https://mqtt.org/)

## 📌 Coursework Status

An academic project was completed; its source code, hardware configuration and supporting documentation are not currently included in this repository.

---

[← Trimester 4 Portfolio](../README.md)
