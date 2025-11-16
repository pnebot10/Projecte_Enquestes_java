# ====================================================================
# Makefile para el proyecto PROP (Gradle Wrapper)
# Este archivo simplifica la ejecución de las tareas de Gradle.
# Asume que los scripts 'gradlew' (Linux/macOS) o 'gradlew.bat' (Windows)
# existen en la misma carpeta FONT.
# ====================================================================

# Variable que define el comando de Gradle Wrapper, adaptándose al sistema operativo.
# Se usa 'gradlew' en Linux/macOS y 'gradlew.bat' en Windows.
# La condición comprueba si el sistema es Windows.
ifeq ($(OS),Windows_NT)
    GRADLE_CMD = ./gradlew.bat
else
    GRADLE_CMD = ./gradlew
endif

# La tarea 'all' es la tarea por defecto (se ejecuta con solo 'make').
# Llama a la tarea de construcción principal de la aplicación y a la de drivers.
all: build buildDrivers

# Tarea para compilar el código y generar el JAR principal (en build/libs/).
build:
	@echo "--- Ejecutando compilación principal (build) ---"
	$(GRADLE_CMD) build

# Tarea para generar los JARs de los drivers.
# Esto genera los archivos *.jar en la estructura ../EXE/DriverXxx/.
buildDrivers:
	@echo "--- Generando los JARs de los Drivers en ../EXE/ ---"
	$(GRADLE_CMD) buildDrivers

# Tarea para limpiar todos los archivos generados.
# Llama a la tarea 'clean' de Gradle, que incluye la limpieza de build/ y la de drivers en ../EXE/.
clean:
	@echo "--- Limpiando archivos generados (build/ y .jar en ../EXE/) ---"
	$(GRADLE_CMD) clean

# Tarea 'PHONY' para asegurar que estas tareas se ejecutan incluso si existen archivos con el mismo nombre.
.PHONY: all build buildDrivers clean