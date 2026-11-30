stage('Compiler les microservices') {
    sh 'mvn -B -DskipTests clean package'
}

stage('Construire les images Docker') {
    sh 'COMPOSE_PROJECT_NAME=examen-blanc-cqrs docker-compose build'
}

stage('Démarrer les services') {
    sh 'COMPOSE_PROJECT_NAME=examen-blanc-cqrs docker-compose up -d --remove-orphans'
}
