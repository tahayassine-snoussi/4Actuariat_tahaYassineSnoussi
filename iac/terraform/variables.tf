variable "sonar_image" {
  description = "Image SonarQube a utiliser"
  type        = string
  default     = "sonarqube:latest"
}

variable "container_name" {
  description = "Nom du conteneur (different de celui de la pipeline, qui s'appelle sonarqube)"
  type        = string
  default     = "sonarqube-iac"
}

variable "host_port" {
  description = "Port expose sur la VM (9000 est deja utilise par le SonarQube de la pipeline)"
  type        = number
  default     = 9001
}

variable "vm_ip" {
  description = "Adresse IP de la VM, utilisee seulement pour l'affichage"
  type        = string
  default     = "192.168.33.10"
}
