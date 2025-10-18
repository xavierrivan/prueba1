pipeline {
    agent any
    
    stages {
        stage('Setup Maven') {
            steps {
                echo 'Descargando Maven...'
                bat '''
                    if not exist "maven" mkdir maven
                    if not exist "maven\\apache-maven-3.9.6" (
                        echo Descargando Maven 3.9.6...
                        powershell -Command "Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip' -OutFile 'maven.zip'"
                        powershell -Command "Expand-Archive -Path 'maven.zip' -DestinationPath 'maven' -Force"
                        del maven.zip
                    )
                '''
            }
        }
        
        stage('Build') {
            steps {
                echo 'Compilando aplicacion...'
                bat '''
                    set JAVA_HOME=C:\\Program Files\\OpenLogic\\jdk-17.0.16.8-hotspot
                    set PATH=%JAVA_HOME%\\bin;%PATH%
                    maven\\apache-maven-3.9.6\\bin\\mvn --version
                    maven\\apache-maven-3.9.6\\bin\\mvn clean compile
                '''
            }
        }
        
        stage('Test') {
            steps {
                echo 'Ejecutando pruebas...'
                bat '''
                    set JAVA_HOME=C:\\Program Files\\OpenLogic\\jdk-17.0.16.8-hotspot
                    set PATH=%JAVA_HOME%\\bin;%PATH%
                    maven\\apache-maven-3.9.6\\bin\\mvn test
                '''
            }
        }
        
        stage('Package') {
            steps {
                echo 'Generando JAR...'
                bat '''
                    set JAVA_HOME=C:\\Program Files\\OpenLogic\\jdk-17.0.16.8-hotspot
                    set PATH=%JAVA_HOME%\\bin;%PATH%
                    maven\\apache-maven-3.9.6\\bin\\mvn package -DskipTests
                '''
            }
        }
    }
    
    post {
        always {
            echo 'Pipeline completado'
        }
        success {
            echo 'Pipeline ejecutado exitosamente'
        }
        failure {
            echo 'Pipeline fallo - Revisar logs'
        }
    }
}
