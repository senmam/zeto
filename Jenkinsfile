
pipeline {
    agent any

    stages {

        stage('Build') {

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
                sh 'cd hello-app && mvn clean package'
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
