
pipeline {
    agent any

    tools {
        jdk 'JDK 21'
        maven 'Maven-3.10'
    }

    stages {

        stage('Git Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Run Test Cases') {
            steps {
                bat 'mvn test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }
    }

    post {
        success {
            echo 'Secondassessment CI Pipeline Successful!'
        }
        failure {
            echo 'Secondassessment CI Pipeline Failed!'
        }
    }
}
