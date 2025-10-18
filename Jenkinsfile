node {
    stage('Build') {
        echo 'Compilando aplicacion...'
        bat 'mvn --version'
        bat 'mvn clean compile'
    }
    
    stage('Test') {
        echo 'Ejecutando pruebas...'
        bat 'mvn test'
    }
    
    stage('Package') {
        echo 'Generando JAR...'
        bat 'mvn package -DskipTests'
    }
    
    stage('Cleanup') {
        echo 'Pipeline completado exitosamente'
    }
}
