# Jenkins Pipeline Test

Este es un proyecto simple para probar pipelines de Jenkins con Java 17.

## Características

- **Java 17**: Aplicación desarrollada con Java 17
- **Spring Boot 3.2.0**: Framework web moderno
- **Maven**: Gestión de dependencias y construcción
- **Docker**: Containerización de la aplicación
- **Jenkins Pipeline**: Pipeline completo de CI/CD

## Estructura del Proyecto

```
├── Jenkinsfile              # Pipeline de Jenkins
├── Dockerfile              # Imagen Docker
├── pom.xml                 # Configuración Maven
└── src/
    ├── main/java/
    │   └── com/example/jenkinspipelinetest/
    │       └── JenkinsPipelineTestApplication.java
    └── test/java/
        └── com/example/jenkinspipelinetest/
            └── JenkinsPipelineTestApplicationTests.java
```

## Endpoints de la Aplicación

- `GET /` - Página principal
- `GET /health` - Verificación de salud
- `GET /info` - Información de la aplicación

## Pipeline de Jenkins

El pipeline incluye las siguientes etapas:

1. **Checkout**: Obtiene el código fuente
2. **Compile**: Compila la aplicación Java
3. **Test**: Ejecuta pruebas unitarias
4. **Package**: Empaqueta la aplicación
5. **Build Docker Image**: Construye imagen Docker
6. **Deploy**: Despliega la aplicación
7. **Health Check**: Verifica que la aplicación funcione

## Configuración en Jenkins

### Requisitos Previos

1. **Java 17** instalado y configurado en Jenkins
2. **Maven 3.9.6** instalado y configurado en Jenkins
3. **Docker** instalado y configurado
4. **Git** configurado

### Pasos para Configurar

1. Crear un nuevo job de tipo "Pipeline" en Jenkins
2. En la configuración del job:
   - Seleccionar "Pipeline script from SCM"
   - Configurar Git con la URL de tu repositorio
   - Especificar el Jenkinsfile en la raíz del proyecto

### Configuración de Herramientas en Jenkins

Ve a `Manage Jenkins > Global Tool Configuration` y configura:

- **JDK**: 
  - Name: `JDK-17`
  - JAVA_HOME: `/path/to/java17`
  
- **Maven**:
  - Name: `Maven-3.9.6`
  - MAVEN_HOME: `/path/to/maven`

## Ejecución Local

### Compilar y Ejecutar

```bash
# Compilar
mvn clean compile

# Ejecutar pruebas
mvn test

# Empaquetar
mvn package

# Ejecutar aplicación
java -jar target/jenkins-pipeline-test-1.0.0.jar
```

### Docker

```bash
# Construir imagen
docker build -t jenkins-pipeline-test:1.0.0 .

# Ejecutar contenedor
docker run -p 8080:8080 jenkins-pipeline-test:1.0.0
```

## Verificación

Una vez desplegada, puedes verificar la aplicación en:

- http://localhost:8080/ - Página principal
- http://localhost:8080/health - Estado de salud
- http://localhost:8080/info - Información de la aplicación

## Notas

- El pipeline está configurado para ejecutarse en el puerto 8080
- Asegúrate de que Docker esté ejecutándose antes de ejecutar el pipeline
- El pipeline incluye notificaciones por email (configura las credenciales en Jenkins)

