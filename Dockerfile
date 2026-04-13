# Tetap menggunakan versi 25 agar kompatibel, tapi versi JRE Alpine yang ringan
FROM bellsoft/liberica-openjre-alpine:25

# Sesuaikan dengan nama file yang ada di folder target kamu
ARG JAR_FILE=target/praktikum6-0.0.1-SNAPSHOT.jar

COPY ${JAR_FILE} app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]

EXPOSE 8080