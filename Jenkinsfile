pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 10, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Test in Python container') {
            steps {
                script {
                    docker.image('python:3.12-slim').inside {
                        sh 'python -m pip install -r requirements.txt'
                        sh 'PYTHONPATH=src python -m pytest -q'
                    }
                }
            }
        }

        stage('Build Docker image') {
            steps {
                sh 'docker build -t tinycalc:${BUILD_NUMBER} .'
            }
        }
    }

    post {
        always {
            echo 'Pipeline finished'
        }
        success {
            echo 'Tests passed and Docker image was built'
        }
        failure {
            echo 'Pipeline failed - inspect the console log'
        }
    }
}
