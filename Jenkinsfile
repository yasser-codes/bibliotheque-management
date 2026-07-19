pipeline {

    agent any

    parameters {
        string(
            name: 'BRANCH_NAME',
            defaultValue: 'main',
            description: 'Branche Git à construire'
        )
    }

    options {
        timestamps()
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    environment {
        APP_NAME = 'bibliotheque-management'
        APP_JAR = 'bibliotheque-management-0.0.1-SNAPSHOT.jar'
        DEPLOY_DIR = 'C:\\Deploy\\bibliotheque-management'
        SONAR_PROJECT_KEY = 'bibliotheque-management'
        EMAIL_RECIPIENT = 'saidadriver.service@gmail.com'
    }

    stages {

        stage('Checkout') {
            steps {
                echo '===== Récupération du projet GitHub ====='
                echo "Branche sélectionnée : ${params.BRANCH_NAME}"

                checkout([
                    $class: 'GitSCM',
                    branches: [[name: "*/${params.BRANCH_NAME}"]],
                    userRemoteConfigs: [[
                        url: 'https://github.com/yasser-codes/bibliotheque-management.git'
                    ]]
                ])
            }
        }

        stage('Build') {
            steps {
                echo '===== Compilation Maven ====='

                bat 'mvnw.cmd -B clean compile'
            }
        }

        stage('Tests et JaCoCo') {
            steps {
                echo '===== Tests JUnit et couverture JaCoCo ====='

                bat 'mvnw.cmd -B verify'
            }
        }

        stage('Analyse SonarQube') {
            steps {
                echo '===== Analyse de qualité SonarQube ====='

                withSonarQubeEnv('SonarQube') {
                    bat '''
                    mvnw.cmd -B sonar:sonar ^
                      -Dsonar.projectKey=%SONAR_PROJECT_KEY% ^
                      -Dsonar.projectName=%APP_NAME% ^
                      -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                    '''
                }
            }
        }

        stage('Vérification du package') {
            steps {
                echo '===== Vérification du fichier JAR ====='

                bat '''
                    dir target
                    
                    if exist target\%APP_JAR% (
                        echo JAR trouvé
                    ) else (
                        echo JAR introuvable
                        exit /b 1
                    )
                    '''
            }
        }

        stage('Deploy') {
            steps {
                echo '===== Déploiement local simulé ====='

                script {
                    try {
                        bat '''
                        if not exist "%DEPLOY_DIR%" mkdir "%DEPLOY_DIR%"
                        copy /Y "target\\%APP_JAR%" "%DEPLOY_DIR%\\"
                        '''

                        echo "Déploiement terminé dans ${env.DEPLOY_DIR}"
                    }
                    catch (Exception erreur) {
                        echo "Erreur de déploiement : ${erreur.getMessage()}"
                        throw erreur
                    }
                }
            }
        }
    }

    post {

        always {
            echo '=========================================='
            echo "Pipeline terminé : ${currentBuild.currentResult}"
            echo '=========================================='

            junit(
                testResults: 'target/surefire-reports/*.xml',
                allowEmptyResults: true
            )
        }

        success {
            echo 'Build, tests, analyse et déploiement réussis.'

            archiveArtifacts(
                artifacts: "target/${env.APP_JAR}",
                fingerprint: true
            )

            archiveArtifacts(
                artifacts: 'target/site/jacoco/**',
                fingerprint: false,
                allowEmptyArchive: true
            )

            emailext(
                to: env.EMAIL_RECIPIENT,
                subject: "✅ Build réussi - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
Bonjour,

Le pipeline CI/CD du projet Bibliothèque s'est terminé avec succès.

Projet : ${env.JOB_NAME}
Build : #${env.BUILD_NUMBER}
Branche : ${params.BRANCH_NAME}
Résultat : ${currentBuild.currentResult}

Jenkins :
${env.BUILD_URL}

Rapport SonarQube :
http://localhost:9000/dashboard?id=${env.SONAR_PROJECT_KEY}

Cordialement,
Jenkins CI/CD
"""
            )
        }

        unstable {
            echo 'Le pipeline contient des avertissements.'

            emailext(
                to: env.EMAIL_RECIPIENT,
                subject: "⚠️ Build instable - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
Le pipeline est terminé avec l'état UNSTABLE.

Projet : ${env.JOB_NAME}
Build : #${env.BUILD_NUMBER}
Branche : ${params.BRANCH_NAME}

Consultez Jenkins :
${env.BUILD_URL}
"""
            )
        }

        failure {
            echo 'Le pipeline a échoué.'

            emailext(
                to: env.EMAIL_RECIPIENT,
                subject: "❌ Build échoué - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
Bonjour,

Le pipeline CI/CD du projet Bibliothèque a échoué.

Projet : ${env.JOB_NAME}
Build : #${env.BUILD_NUMBER}
Branche : ${params.BRANCH_NAME}
Résultat : ${currentBuild.currentResult}

Console Jenkins :
${env.BUILD_URL}console

Cordialement,
Jenkins CI/CD
"""
            )
        }

        aborted {
            echo 'Le pipeline a été annulé.'
        }
    }
}
