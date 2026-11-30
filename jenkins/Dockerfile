FROM jenkins/jenkins:lts-jdk21

USER root
RUN apt-get update \
    && apt-get install -y --no-install-recommends maven docker.io docker-compose \
    && rm -rf /var/lib/apt/lists/*

RUN jenkins-plugin-cli --plugins workflow-aggregator

COPY init.groovy.d/ /usr/share/jenkins/ref/init.groovy.d/

USER jenkins
