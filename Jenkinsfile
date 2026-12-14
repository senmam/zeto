
pipeline {
    agent any

    stages {

       stage('Checkout') {
                                    
            steps {
                sh 'java -version'
                sh 'mvn -version'
                sh 'mvn clean package'

                git branch: 'main',
                    url: 'https://github.com/senmam/zeto.git'
            }
        }

        stage('Build') {
            steps {
                steps {
                     dir('hello-app') {
                        sh 'pwd'
                        sh 'mvn clean package'
                }
            }
        }
    }

    post {
        success {
            echo 'Build zakończony sukcesem!'
        }

        failure {
            echo 'Build zakończony błędem!'
        }
    }
}
