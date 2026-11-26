FROM jenkins/jenkins:lts-jdk21

USER root

# Docker CLI, Git i Python potrzebne pipeline'om.
# Docker komunikuje się z daemonem hosta przez docker.sock.
RUN apt-get update \
    && apt-get install -y --no-install-recommends \
        docker.io \
        docker-cli \
        git \
        python3 \
        python3-venv \
        ca-certificates \
    && rm -rf /var/lib/apt/lists/*

COPY plugins.txt /usr/share/jenkins/ref/plugins.txt

RUN jenkins-plugin-cli \
    --plugin-file /usr/share/jenkins/ref/plugins.txt

USER jenkins
