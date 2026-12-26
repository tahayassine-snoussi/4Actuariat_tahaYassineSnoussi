terraform {
  required_version = ">= 1.5.0"

  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 3.0"
    }
  }
}

provider "docker" {
  host = "unix:///var/run/docker.sock"
}

# Image SonarQube (meme image que le conteneur existant)
resource "docker_image" "sonarqube" {
  name         = var.sonar_image
  keep_locally = true
}

# Volumes nommes : les donnees survivent a un terraform apply
resource "docker_volume" "data" {
  name = "${var.container_name}-data"
}

resource "docker_volume" "extensions" {
  name = "${var.container_name}-extensions"
}

resource "docker_volume" "logs" {
  name = "${var.container_name}-logs"
}

# Conteneur SonarQube
resource "docker_container" "sonarqube" {
  name    = var.container_name
  image   = docker_image.sonarqube.image_id
  restart = "unless-stopped"

  env = [
    "SONAR_ES_BOOTSTRAP_CHECKS_DISABLE=true",
    "SONAR_VALIDATEWEBHOOKS=false",
  ]

  ports {
    internal = 9000
    external = var.host_port
  }

  volumes {
    volume_name    = docker_volume.data.name
    container_path = "/opt/sonarqube/data"
  }

  volumes {
    volume_name    = docker_volume.extensions.name
    container_path = "/opt/sonarqube/extensions"
  }

  volumes {
    volume_name    = docker_volume.logs.name
    container_path = "/opt/sonarqube/logs"
  }
}
