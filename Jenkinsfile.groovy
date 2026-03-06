pipeline {
    agent any
    triggers {
  cron '* * * * *'
   }
    stages {

        stage('Clone') {
            steps {
                echo "Cloning project..."
            }
        }

        stage('Build') {
            steps {
                echo "Building website..."
            }
        }

        stage('Test') {
            steps {
                echo "Testing project..."
            }
        }

        stage('Deploy') {
            steps {
                echo "Deploying website..."
            }
        }

    }
}
