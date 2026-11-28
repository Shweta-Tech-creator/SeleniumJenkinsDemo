
pipeline {
    agent any

    stages {

        stage('Checkout GitHub Code') {
            steps {
                checkout scm
                echo 'Source code downloaded from GitHub'
            }
        }

        stage('Check Java and Maven') {
            steps {
                sh '''
                    export PATH="/opt/homebrew/bin:/usr/local/bin:$PATH"
                    export JAVA_HOME=$(/usr/libexec/java_home -v 21)

                    java -version
                    mvn -version
                '''
            }
        }

        stage('Execute Selenium Tests') {
            steps {
                sh '''
                    export PATH="/opt/homebrew/bin:/usr/local/bin:$PATH"
                    export JAVA_HOME=$(/usr/libexec/java_home -v 21)

                    mvn clean test
                '''
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }
    }
}
