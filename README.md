# TP3 - Kubernetes Minikube

Deploiement d'une API REST Java (Spring Boot) sur Kubernetes avec Minikube.

**Image Docker** : [ergowmr/myservice:1](https://hub.docker.com/r/ergowmr/myservice)

## Le service

API REST en JSON :
- `GET /` : message d'accueil + infos du service
- `GET /status` : etat du service (hostname du pod)

## Prerequis

- [Docker Desktop](https://www.docker.com/get-started)
- [Minikube](https://minikube.sigs.k8s.io/docs/start/)

```bash
minikube start
minikube dashboard
```

## Build et push de l'image Docker

```bash
cd MyService
docker build -t ergowmr/myservice:1 .
docker run -p 4000:8080 -t ergowmr/myservice:1
# Test : http://localhost:4000
docker push ergowmr/myservice:1
```

## Deploiement Kubernetes

```bash
kubectl apply -f myservice-deployment.yml
kubectl get pods
kubectl describe pods
```

## Exposition via NodePort

```bash
kubectl apply -f myservice-service.yml
minikube service myservice --url
```

## Scaling

```bash
kubectl scale --replicas=2 deployment/myservice
kubectl get pods
```

## Exposition via LoadBalancer

```bash
kubectl delete service myservice
kubectl apply -f myservice-loadbalancing-service.yml
minikube service myservice --url
```

## Deploiement avec fichiers YAML

```bash
kubectl apply -f myservice-deployment.yml
kubectl apply -f myservice-service.yml
# ou
kubectl apply -f myservice-loadbalancing-service.yml
```

## Ingress

```bash
minikube addons enable ingress
kubectl get pods -n ingress-nginx
kubectl apply -f myservice-service.yml
kubectl apply -f ingress.yml
kubectl get ingress
```

Ajouter dans `/etc/hosts` :
```
127.0.0.1 myservice.info
```

```bash
minikube tunnel
```

Tester : http://myservice.info/

## Second service

Deploiement d'un second service (http-echo) avec routage via Ingress :

```bash
kubectl apply -f myservice2-deployment.yml
kubectl apply -f myservice2-service.yml
kubectl apply -f ingress.yml
```

Tester :
- http://myservice.info/ (service principal)
- http://myservice.info/service2 (second service)

## Nettoyage

```bash
kubectl delete -f ingress.yml
kubectl delete -f myservice-service.yml
kubectl delete -f myservice-deployment.yml
kubectl delete -f myservice2-service.yml
kubectl delete -f myservice2-deployment.yml
```
