
all: build buildDrivers

build:
	./gradlew build

buildDrivers:
	./gradlew buildDrivers

test:
	./gradlew test

run:
	./gradlew run

jar:
	./gradlew jar

assembleDist:
	./gradlew assembleDist

clean:
	./gradlew clean

exe_DriverAnalitzaEnquesta: buildDrivers
	java -jar ../EXE/DriverAnalitzaEnquesta/DriverAnalitzaEnquesta.jar

exe_DriverEnquesta: buildDrivers
	java -jar ../EXE/DriverEnquesta/DriverEnquesta.jar

exe_DriverRespostes: buildDrivers
	java -jar ../EXE/DriverRespostes/DriverRespostes.jar

exe_DriverRol: buildDrivers
	java -jar ../EXE/DriverRol/DriverRol.jar

exe_DriverUsuari: buildDrivers
	java -jar ../EXE/DriverUsuari/DriverUsuari.jar






.PHONY: all build buildDrivers clean test run jar assembleDist