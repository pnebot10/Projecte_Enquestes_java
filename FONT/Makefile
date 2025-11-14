# Directori on Gradle compila les classes
BUILD_DIR = build/classes/java/main
CP = $(BUILD_DIR)

# ---------- Targets generals ----------

# Per defecte: compila
default: classes

# Compilar les classes (més ràpid que build perquè no fa tests ni jar)
classes:
	./gradlew classes

# Si vols fer build complet (tests, jar, etc.)
build:
	./gradlew build

clean:
	./gradlew clean

# ---------- Drivers ----------

# DriverUsuari
run-driver-usuari: classes
	java -cp $(CP) drivers.DriverUsuari

# DriverEnquesta
run-driver-enquesta: classes
	java -cp $(CP) drivers.DriverEnquesta

# DriverDomini
run-driver-domini: classes
	java -cp $(CP) drivers.DriverDomini

# DriverRol
run-driver-rol: classes
	java -cp $(CP) drivers.DriverRol

# DriverAnalitzaEnquesta
run-driver-analitza-enquesta: classes
	java -cp $(CP) drivers.DriverAnalitzaEnquesta

.PHONY: default classes build clean \
        run-driver-usuari run-driver-enquesta \
        run-driver-domini run-driver-rol run-driver-analitza-enquesta
