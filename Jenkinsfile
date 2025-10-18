pipeline {
    agent any
    
    stages {
        stage('Checkout') {
            steps {
                echo 'Obteniendo codigo fuente...'
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                echo 'Compilando aplicacion...'
                bat 'mvn --version'
                bat 'mvn clean compile'
            }
        }
        
        stage('Test') {
            steps {
                echo 'Ejecutando pruebas...'
                bat 'mvn test'
            }
        }
        
        stage('Package') {
            steps {
                echo 'Generando JAR...'
                bat 'mvn package -DskipTests'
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
