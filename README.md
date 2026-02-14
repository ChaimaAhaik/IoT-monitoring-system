# IoT Monitoring System

A Java-based IoT patient monitoring system that simulates glucose level monitoring with real-time alerts. The system demonstrates several design patterns including **Singleton**, **Observer**, and **Factory**.

## Features

- **Real-time glucose monitoring** for multiple patients
- **Automated alerts** with color-coded output:
  - 🔴 **Red** for HYPERGLYCEMIA (high glucose > 140 mg/dL)
  - 🟡 **Yellow** for HYPOGLYCEMIA (low glucose < 70 mg/dL)
- **Multiple observers** receiving notifications (Doctor, Nurse, Medical Logger)
- **Simulated glucose sensor** generating random readings

## Project Structure

```
IoT-monitoring-system/
├── core/
│   ├── MonitoringSystem.java    # Singleton - central monitoring hub
│   └── Patient.java             # Patient entity with sensor
├── devices/
│   ├── Device.java              # Abstract device class
│   └── GlucoseSensor.java       # Glucose sensor implementation
├── factory/
│   └── DeviceFactory.java       # Factory for creating devices
├── observer/
│   ├── AlertObserver.java       # Observer interface
│   ├── DoctorAlert.java         # Doctor notifications (colored)
│   ├── MedicalLogger.java       # Medical logging
│   └── NurseDashboard.java      # Nurse dashboard notifications
├── main/
│   └── Main.java                # Entry point
├── Makefile
└── README.md
```

## Design Patterns Used

| Pattern | Implementation |
|---------|----------------|
| **Singleton** | `MonitoringSystem` - ensures single monitoring instance |
| **Observer** | `AlertObserver` interface with `DoctorAlert`, `NurseDashboard`, `MedicalLogger` |
| **Factory** | `DeviceFactory` - creates sensor devices |

### Problem → Pattern → Benefit Analysis

#### 1. Singleton Pattern (`MonitoringSystem`)

| | Description |
|---|---|
| **Problem** | Multiple instances of the monitoring system could lead to inconsistent patient data, duplicate alerts, and resource conflicts. We need a single, centralized point to manage all patients and observers. |
| **Pattern** | **Singleton** - Restricts instantiation to one object via private constructor and static `getInstance()` method with lazy initialization. |
| **Benefit** | ✅ Guarantees a single source of truth for patient monitoring<br>✅ Global access point from anywhere in the application<br>✅ Prevents resource duplication and conflicting states<br>✅ Thread-safe with `synchronized` keyword |

#### 2. Observer Pattern (`AlertObserver`, `DoctorAlert`, `NurseDashboard`, `MedicalLogger`)

| | Description |
|---|---|
| **Problem** | When a patient's glucose reading changes, multiple parties (doctors, nurses, loggers) need to be notified. Hard-coding these notifications creates tight coupling and makes it difficult to add new notification types. |
| **Pattern** | **Observer** - Defines a one-to-many dependency where the `MonitoringSystem` (subject) notifies all registered `AlertObserver` implementations when patient data changes. |
| **Benefit** | ✅ Loose coupling between monitoring logic and alert handlers<br>✅ Easy to add new observers without modifying existing code (Open/Closed Principle)<br>✅ Each observer handles notifications independently<br>✅ Runtime flexibility to add/remove observers |

#### 3. Factory Pattern (`DeviceFactory`)

| | Description |
|---|---|
| **Problem** | Creating sensor devices directly in client code (`new GlucoseSensor(...)`) spreads instantiation logic, makes it hard to change device types, and violates encapsulation of creation details. |
| **Pattern** | **Factory** - Centralizes object creation in `DeviceFactory.createGlucoseSensor()`, hiding instantiation details from clients. |
| **Benefit** | ✅ Centralized device creation logic<br>✅ Easy to add new device types (HeartRateSensor, BloodPressureSensor, etc.)<br>✅ Client code doesn't depend on concrete classes<br>✅ Simplifies testing with mock devices |

## UML Class Diagram

The UML class diagram is available in PlantUML format:

📁 **Location:** `diagrams/class-diagram.puml`

To generate the diagram:
- Use [PlantUML Online Server](https://www.plantuml.com/plantuml)
- Or install PlantUML extension in VS Code
- Or run: `java -jar plantuml.jar diagrams/class-diagram.puml`

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                            MonitoringSystem                                  │
│                             <<Singleton>>                                    │
├─────────────────────────────────────────────────────────────────────────────┤
│  - instance: MonitoringSystem                                                │
│  - patients: List<Patient>                                                   │
│  - observers: List<AlertObserver>                                            │
├─────────────────────────────────────────────────────────────────────────────┤
│  + getInstance(): MonitoringSystem                                           │
│  + addPatient(patient): void                                                 │
│  + addObserver(observer): void                                               │
│  + monitor(interval): void                                                   │
└───────────────────────────────┬─────────────────────────────────────────────┘
                                │ notifies
                                ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                         <<interface>>                                        │
│                          AlertObserver                                       │
├─────────────────────────────────────────────────────────────────────────────┤
│  + notify(patient, value, status, date): void                                │
└───────────────────────────────┬─────────────────────────────────────────────┘
                                │
          ┌─────────────────────┼─────────────────────┐
          │                     │                     │
          ▼                     ▼                     ▼
   ┌─────────────┐      ┌──────────────┐      ┌───────────────┐
   │ DoctorAlert │      │MedicalLogger │      │NurseDashboard │
   └─────────────┘      └──────────────┘      └───────────────┘

┌─────────────────┐         ┌─────────────────┐
│  DeviceFactory  │ creates │     Device      │
│   <<Factory>>   │────────▶│   <<abstract>>  │
└─────────────────┘         └────────┬────────┘
                                     │
                                     ▼
                            ┌─────────────────┐
                            │  GlucoseSensor  │
                            └─────────────────┘
```

## Requirements

- Java JDK 8 or higher
- Make (optional, for using Makefile commands)

## Usage

### Using Makefile

```bash
# Compile and run
make run

# Compile only
make compile

# Clean compiled files
make clean

# Show help
make help
```

### Manual Compilation

```bash
# Compile
javac -d . main/Main.java core/*.java devices/*.java factory/*.java observer/*.java

# Run
java main.Main
```

## Sample Output

```
=== Monitoring Cycle === 2026-02-14T08:19:13 ===
[Medical Logger] PatientID: 1 | Value: 131.2 | Status: Normal
[Nurse Dashboard] Patient: Ali | Glucose: 131.2 mg/dL | Status: Normal
[DOCTOR ALERT] Critical condition for patient: Douae | Glucose: 65.7 mg/dL | Status: HYPOGLYCEMIA
```

## Configuration

In `Main.java`, you can adjust:
- **Monitoring interval**: Change `monitoringSystem.monitor(36000)` (milliseconds)
- **Glucose thresholds**: Modify min/max values in `DeviceFactory.createGlucoseSensor(70, 140)`
- **Patients**: Add/remove patients using `monitoringSystem.addPatient()`
