pipeline {
    agent any
    
    tools {
        maven 'Maven-3.9.6'
        jdk 'JDK-17'
    }
    
    environment {
        APP_NAME = 'jenkins-pipeline-test'
        APP_VERSION = '1.0.0'
        DOCKER_IMAGE = "${APP_NAME}:${APP_VERSION}"
    }
    
    stages {
        stage('Checkout') {
            steps {
                echo 'Obteniendo código fuente...'
                checkout scm
            }
        }
        
        stage('Compile') {
            steps {
                echo 'Compilando aplicación Java 17...'
                sh 'mvn clean compile'
            }
        }
        
        stage('Test') {
            steps {
                echo 'Ejecutando pruebas unitarias...'
                sh 'mvn test'
            }
            post {
                always {
                    publishTestResults testResultsPattern: 'target/surefire-reports/*.xml'
                }
            }
        }
        
        stage('Package') {
            steps {
                echo 'Empaquetando aplicación...'
                sh 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
        
        stage('Build Docker Image') {
            steps {
                echo 'Construyendo imagen Docker...'
                script {
                    def image = docker.build("${DOCKER_IMAGE}")
                    docker.withRegistry('', 'docker-hub-credentials') {
                        image.push()
                    }
                }
            }
        }
        
        stage('Deploy') {
            steps {
                echo 'Desplegando aplicación...'
                sh '''
                    # Detener contenedor existente si existe
                    docker stop ${APP_NAME} || true
                    docker rm ${APP_NAME} || true
                    
                    # Ejecutar nueva versión
                    docker run -d --name ${APP_NAME} -p 8080:8080 ${DOCKER_IMAGE}
                '''
            }
        }
        
        stage('Health Check') {
            steps {
                echo 'Verificando salud de la aplicación...'
                sh '''
                    sleep 10
                    curl -f http://localhost:8080/health || exit 1
                    echo "Aplicación desplegada correctamente"
                '''
            }
        }
    }
    
    post {
        always {
            echo 'Pipeline completado'
            cleanWs()
        }
        success {
            echo '✅ Pipeline ejecutado exitosamente'
            mail to: 'admin@example.com',
                 subject: "Pipeline ${env.JOB_NAME} - ${env.BUILD_NUMBER} - SUCCESS",
                 body: "El pipeline se ejecutó correctamente. Build: ${env.BUILD_URL}"
        }
        failure {
            echo '❌ Pipeline falló'
            mail to: 'admin@example.com',
                 subject: "Pipeline ${env.JOB_NAME} - ${env.BUILD_NUMBER} - FAILED",
                 body: "El pipeline falló. Build: ${env.BUILD_URL}"
        }
    }
}
