# Infrastructure as Code

- terraform/ : cree un SonarQube de demonstration (conteneur sonarqube-iac, port 9001, volumes nommes).
- ansible/   : configure ce SonarQube (mot de passe admin, projet, webhook Jenkins, jeton).

Le SonarQube de la pipeline (conteneur `sonarqube`, port 9000) n'est pas modifie.

## Terraform
    cd iac/terraform
    terraform init
    terraform plan
    terraform apply
    terraform destroy   # supprime le conteneur et les volumes crees

## Ansible
    cd iac/ansible
    ansible-playbook -i inventory.ini sonarqube.yml -e sonar_new_password='MotDePasseFort123!'
    # avec jeton d'analyse :
    ansible-playbook -i inventory.ini sonarqube.yml -e sonar_new_password='MotDePasseFort123!' -e generate_token=true

Ne jamais commiter le mot de passe ni le jeton.
