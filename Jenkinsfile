pipeline {

    agent any
    
     tools {
        maven 'Maven3'
    }

    stages {
		 stage('Check Maven') {
    steps {
        bat 'mvn -version'
    }
        }


        stage('Checkout') {
            steps {
                echo 'Code checked out from GitLab'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Pipeline completed successfully'
        }

        failure {
            echo 'Pipeline failed'
        }
    }
}
