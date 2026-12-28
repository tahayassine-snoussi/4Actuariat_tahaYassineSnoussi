# eureka-server (service registry)

Netflix Eureka server of the project (light microservice bonus).

## What it does

- Every application that starts with the Eureka client (here the `backend`) **registers** itself: name, IP address, port.
- It sends a **heartbeat** every 10 seconds. If the heartbeats stop for 30 seconds, Eureka removes the instance.
- Any client can **ask the registry** where a service is, instead of using a fixed address (service discovery).

## How it is deployed

| Item | Value |
|---|---|
| Image | tahayassinesnoussi_4actuariat_appgestiondesprojets-eureka:BUILD_NUMBER (built by the Jenkins stage Docker - Build des images, pushed to Docker Hub) |
| Kubernetes | Deployment `eureka` and Service `eureka-service` in the namespace devops (k8s/app.yaml) |
| Inside the cluster | http://eureka-service:8761/eureka/ (the backend gets it from the ConfigMap variable EUREKA_URL) |
| Dashboard | NodePort 30761, exposed on the VM port 8761 by a socat proxy (one-time command below) |

Dashboard proxy, to run once in the VM (same method as the ports 4200 and 8083):

```
docker run -d --name k8s-eureka-proxy --restart=unless-stopped --network minikube --ip 192.168.49.102 -p 8761:8761 alpine/socat tcp-listen:8761,fork,reuseaddr tcp-connect:minikube:30761
```

## Verification

```
kubectl get pods,svc -n devops
kubectl exec -n devops deployment/eureka -- wget -qO- http://localhost:8761/eureka/apps
curl -s http://localhost:8083/discovery/services
curl -s http://localhost:4200/api/discovery/services
```

Browser: http://192.168.33.10:8761 (dashboard, the application BACKEND must be UP) and http://192.168.33.10:4200/api/discovery/services.

## Notes

- Versions: Spring Boot 4.1.0 needs the Spring Cloud release train 2025.1.5 (the 2025.1.1 train refuses Boot 4.1; 2025.1.5 also fixes a credential leak in the Eureka dashboard).
- Lab settings: self preservation is disabled and the dashboard has no login. Do not use these settings in production.
- Memory: the JVM is limited with -Xmx256m and the pod has a 640 Mi limit.
