
pipeline {

    agent any

    environment {
        DOCKER_REPO = 'jayanthi1406/mocktest-01'
    }

    tools {
        maven 'maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Pulling code from GitHub...'
                checkout scm
            }
        }

        stage('Validate') {
            steps {
                echo 'Validating Maven project...'
                bat 'mvn validate'
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java application...'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running JUnit test cases...'
                bat 'mvn test'
            }

            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Generating Maven JAR...'
                bat 'mvn package -DskipTests'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis...'

                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image...'

                bat 'docker build -t %DOCKER_REPO%:%BUILD_NUMBER% .'
            }
        }

        stage('Docker Tag') {
            steps {
                echo 'Creating latest tag...'

                bat 'docker tag %DOCKER_REPO%:%BUILD_NUMBER% %DOCKER_REPO%:latest'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'docker-credentials',
                        usernameVariable: 'DOCKER_USERNAME',
                        passwordVariable: 'DOCKER_PASSWORD'
                    )
                ]) {

                    bat '''
                        @echo off

                        echo Logging into Docker Hub...

                        powershell.exe -NoProfile -NonInteractive -Command "$env:DOCKER_PASSWORD | docker login --username $env:DOCKER_USERNAME --password-stdin; exit $LASTEXITCODE"

                        if errorlevel 1 exit /b 1

                        echo Pushing build number image...

                        docker push %DOCKER_REPO%:%BUILD_NUMBER%

                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo Pushing latest image...

                        docker push %DOCKER_REPO%:latest

                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo Both images pushed successfully!

                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'DevOps Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check console output.'
        }
    }
}
