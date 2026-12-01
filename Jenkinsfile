pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Getting Java project from GitHub'
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java application'
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running Java unit tests'
                sh 'mvn test'
            }
        }
    }
}
