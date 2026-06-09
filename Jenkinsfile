pipeline {
    agent any

    tools {
        maven 'Maven 3.9'
        jdk 'Java 21'
    }

    options {
        timeout(time: 1, unit: 'HOURS')
        ansiColor('xterm')
        disableConcurrentBuilds()
    }

    stages {
        stage('Checkout') {
            steps {
                cleanWs()
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling codebase...'
                bat 'mvn clean compile'
            }
        }

        stage('Run UI & API Tests') {
            steps {
                echo 'Executing Cucumber UI and REST Assured API tests...'
                // runs Chrome and Edge thread-safe test suite configured in testng.xml
                bat 'mvn test -Dbrowser=chrome'
            }
        }
    }

    post {
        always {
            echo 'Archiving Extent HTML and Cucumber Reports...'
            publishHTML([allowMissing: false, 
                         alwaysLinkToLastBuild: true, 
                         keepAll: true, 
                         reportDir: 'target/ExtentReports', 
                         reportFiles: 'ExtentReport.html', 
                         reportName: 'Extent Reports', 
                         reportTitles: 'SauceDemo Execution'])
            
            publishHTML([allowMissing: false, 
                         alwaysLinkToLastBuild: true, 
                         keepAll: true, 
                         reportDir: 'target/cucumber-reports', 
                         reportFiles: 'cucumber-pretty.html', 
                         reportName: 'Cucumber Pretty Report', 
                         reportTitles: 'Cucumber Pretty Report'])

            archiveArtifacts artifacts: 'target/screenshots/**/*.png,logs/framework.log', allowEmptyArchive: true
        }
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Please inspect generated reports and failure logs.'
        }
    }
}
