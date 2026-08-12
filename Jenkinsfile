pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    stages {
        stage('Build') {
            steps {
                echo 'Building Student Management application...'
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                echo 'Running student application tests...'
                bat 'mvn test'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying Student Management application...'
                bat 'echo Deployment successful'
            }
        }
    }

    post {
        success {
            echo 'Student Management CI/CD Pipeline completed successfully!'
        }
        failure {
            echo 'Student Management CI/CD Pipeline failed.'
        }
    }
}
