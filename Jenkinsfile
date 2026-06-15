pipeline {

    agent any
    
     tools {
        maven 'Maven3'
    }
    
    triggers {
        cron('H 1 * * *')
        pollSCM('H/5 * * * *')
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
            archiveArtifacts artifacts: 'target/surefire-reports/*.xml', allowEmptyArchive: true
        }

        success {
            echo 'Pipeline completed successfully'
        }

        failure {
            echo 'Pipeline failed'
        }
    }
}
