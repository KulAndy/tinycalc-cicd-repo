
FROM jenkins/jenkins:lts-jdk21

USER root

ARG DOCKER_GID=999

# Docker CLI potrzebny do komunikacji z daemonem hosta
RUN apt-get update \
    && apt-get install -y --no-install-recommends docker.io \
    && rm -rf /var/lib/apt/lists/*

# Dostęp użytkownika Jenkins do socketu Dockera
RUN groupadd -g ${DOCKER_GID} docker-host \
    || groupmod -g ${DOCKER_GID} docker-host \
    && usermod -aG docker-host jenkins

COPY plugins.txt /usr/share/jenkins/ref/plugins.txt

RUN jenkins-plugin-cli \
    --plugin-file /usr/share/jenkins/ref/plugins.txt

USER jenkins
