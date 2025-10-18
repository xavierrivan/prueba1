pipeline {
    agent any
    
    tools {
        maven 'Maven-3.9.6'
        jdk 'JDK-17'
    }
    
    stages {
        stage('Checkout') {
            steps {
                echo 'Obteniendo codigo fuente...'
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                echo 'Compilando y ejecutando pruebas...'
                sh 'mvn clean compile test package'
            }
        }
        
        stage('Archive') {
            steps {
                echo 'Archivando JAR generado...'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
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
