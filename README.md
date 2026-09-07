# Ramas y conflictos - P03

Resolución de un conflicto de integración controlado utilizando Git. Se documenta la trazabilidad mediante la fusión de ramas y la validación de calidad.

## Herramientas y Versiones
* **Java:** 11 (OpenJDK)
* **Gestor de dependencias:** Maven 
* **Pruebas Unitarias:** JUnit 5.9.2
* **Cobertura de Código:** JaCoCo 0.8.15
* **Análisis estático:** SonarQube (Docker LTS Community)
* **Control de versiones:** Git 2.55.0

## Guía Breve de Reproducción (P03)

Para clonar el proyecto y comprobar la resolución del conflicto, ejecuta los siguientes comandos:

1. **Clonar el repositorio y entrar al directorio:**
   ```bash
   git clone https://github.com/0Dezzigner/uv-tcs-p01.git
   cd uv-tcs-p01


2. **Cambiar a la rama Practica 3:**
   ```bash
   git checkout uv-tcs-p03


3.  **Ejecutar las pruebas unitarias:**
    ```bash
     mvn clean test 

4. **Ejecutar análisis con SonarQube y reporte de JaCoCo:**
   Nota: Si no cuentas con un servidor SonarQube local, puedes levantar una instancia rápida mediante Docker con:
   ```bash
    docker run -d --name sonarqube -p 9000:9000 sonarqube:lts-community
   
   mvn clean org.jacoco:jacoco-maven-plugin:prepare-agent verify org.jacoco:jacoco-maven-plugin:report org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=admin -Dsonar.password=TU_CONTRASEÑA
   

6. **Salida esperada:**
   ```bash
   [INFO] ANALYSIS SUCCESSFUL, you can find the results at: http://localhost:9000/dashboard?id=com.uv%3Aventas-prototipo
   [INFO] ------------------------------------------------------------------------
   [INFO] BUILD SUCCESS
