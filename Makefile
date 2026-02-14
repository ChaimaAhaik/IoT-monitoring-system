.PHONY: compile run clean help

SOURCES = main/Main.java core/MonitoringSystem.java core/Patient.java \
          devices/Device.java devices/GlucoseSensor.java \
          factory/DeviceFactory.java \
          observer/AlertObserver.java observer/DoctorAlert.java \
          observer/MedicalLogger.java observer/NurseDashboard.java

help:
	@echo "Available targets:"
	@echo "  make compile  - Compile all Java files"
	@echo "  make run      - Run the Main class"
	@echo "  make clean    - Remove compiled class files"
	@echo "  make all      - Compile and run"

compile:
	@echo "Compiling Java files..."
	javac -d . $(SOURCES)
	@echo "Compilation complete!"

run: compile
	@echo "Running IoT Monitoring System..."
	java main.Main

clean:
	@echo "Cleaning up compiled files..."
	find . -name "*.class" -delete
	@echo "Cleanup complete!"

all: clean compile run
