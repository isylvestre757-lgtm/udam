#!/usr/bin/env groovy

node {
    stage('checkout') {
        checkout scm
    }

    stage('check java') {
        sh "java -version"
    }

    stage('clean') {
        sh "chmod +x mvnw"
        sh "./mvnw clean"
    }
   

    stage('packaging') {
        sh "./mvnw verify -Pprod -DskipTests"
        archiveArtifacts artifacts: '**/target/*.jar', fingerprint: true
    }

   stage('Deploy') {
     sh "cp /var/lib/jenkins/workspace/udam/target/udam-0.0.1-SNAPSHOT.jar /home/srvgestamo/script/udam"   
     
    /*  sh "cd /home/srvgestamo/script/gestamo && ./restart_gestamo.sh" */
      
     
   }
   
   /* 
    stage('Publish') {
     sh "./mvnw deploy -DskipTests"
   }*/
}
