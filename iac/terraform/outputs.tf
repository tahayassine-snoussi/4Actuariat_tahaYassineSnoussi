output "sonarqube_url" {
  description = "Adresse de SonarQube cree par Terraform"
  value       = "http://${var.vm_ip}:${var.host_port}"
}

output "container_name" {
  value = docker_container.sonarqube.name
}
