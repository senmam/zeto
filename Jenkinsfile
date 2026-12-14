node {
    stage('Preparation') { // for display purposes
        // Get some code from a GitHub repository
        git clone 'https://github.com/senmam/zeto.git'
    }
    stage('Build') {
        // Run the build. You must have Maven installed.
        if (isUnix()) {
            sh 'cd hello-app && mvn clean package'
        } else {
            bat 'mvn -Dmaven.test.failure.ignore clean package'
        }
    }
    stage('Results') {
        //junit '**/target/surefire-reports/TEST-*.xml'
        archiveArtifacts 'target/*.jar'
    }
}
