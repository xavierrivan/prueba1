pipeline {
    agent any
    
    tools {
        maven 'Maven-3.9.6'
        jdk 'JDK-17'
    }
    
    environment {
        APP_NAME = 'jenkins-pipeline-test'
        APP_VERSION = '1.0.0'
    }
    
    stages {
        stage('Checkout') {
            steps {
                echo '📥 Obteniendo código fuente...'
                checkout scm
            }
        }
        
        stage('Compile') {
            steps {
                echo '🔨 Compilando aplicación Java 17...'
                bat 'mvn clean compile'
            }
        }
        
        stage('Test') {
            steps {
                echo '🧪 Ejecutando pruebas unitarias...'
                bat 'mvn test'
            }
            post {
                always {
                    publishTestResults testResultsPattern: 'target/surefire-reports/*.xml'
                }
            }
        }
        
        stage('Package') {
            steps {
                echo '📦 Generando JAR de la aplicación...'
                bat 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
        
        stage('Verify JAR') {
            steps {
                echo '✅ Verificando que el JAR se generó correctamente...'
                bat '''
                    if exist "target\\*.jar" (
                        echo "JAR generado exitosamente:"
                        dir target\\*.jar
                    ) else (
                        echo "Error: No se encontró el archivo JAR"
                        exit 1
                    )
                '''
            }
        }
    }
    
    post {
        always {
            echo '🏁 Pipeline completado'
            cleanWs()
        }
        success {
            echo '✅ Pipeline ejecutado exitosamente - JAR generado correctamente'
        }
        failure {
            echo '❌ Pipeline falló - Revisar logs para más detalles'
        }
    }
}
