# Venta en Memoria - P02

Implementación de las entidades `Venta` y `DetalleVenta`, utilizando el Objeto de Valor `Monto`. El modelo protege sus invariantes lanzando `VentaException` y cuenta con validación de calidad mediante SonarQube.

## Herramientas y Versiones
* **Java:** 11 (OpenJDK)
* **Gestor de dependencias:** Maven 
* **Pruebas Unitarias:** JUnit 5.9.2
* **Análisis estático:** SonarQube (Docker LTS Community)
* **Control de versiones:** Git 2.55.0

## Como probar Venta en Memoria - P02

Para clonar y probar este proyecto, ejecuta los siguientes comandos:

1. **Clonar el repositorio y entrar al directorio:**
   ```bash
   git clone https://github.com/0Dezzigner/uv-tcs-p01.git
   cd uv-tcs-p01


2. **Cambiar a la rama Practica 2:**
   ```bash
   git checkout uv-tcs-p02


3.  **Ejecutar las pruebas unitarias:**
    ```bash
     mvn clean test 

4. **Ejecutar analisis con SonatQube:**
   (Nota: Si no cuentas con un servidor SonarQube local, puedes levantar una instancia rápida mediante Docker con el siguiente comando:
   ```bash
   docker run -d --name sonarqube -p 9000:9000 sonarqube:lts-community
   
   mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=admin -Dsonar.password=TU_CONTRASEÑA
   

6. **Salida esperada:**
   ```bash
   [INFO] ANALYSIS SUCCESSFUL, you can find the results at: http://localhost:9000/dashboard?id=com.uv%3Aventas-prototipo
   [INFO] ------------------------------------------------------------------------
   [INFO] BUILD SUCCESS
   [INFO] ------------------------------------------------------------------------
