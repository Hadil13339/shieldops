# 🛡️ ShieldOps

Projet DevSecOps : API Spring Boot de conseils en cybersécurité, livrée par une pipeline CI/CD sécurisée et supervisée.

## Fonctionnalités
| Endpoint | Description |
|---|---|
| `/` | Page web : conseil aléatoire + état de la pipeline |
| `/api/tips` | Liste des conseils |
| `/api/tips/random` | Un conseil aléatoire |
| `/api/status` | Statut de l'application |
| `/actuator/health`, `/actuator/prometheus` | Supervision |

## Pipeline DevSecOps (GitHub Actions)
| Étape | Outil | Type |
|---|---|---|
| Build & tests | Maven / JUnit | Qualité |
| Secrets | Gitleaks | Secret scanning |
| Code source | SonarCloud | SAST |
| Image Docker | Trivy | SCA / Container |
| Application en marche | OWASP ZAP | DAST |
| Livraison | Docker Hub | CD |

## Durcissement
- En-têtes HTTP de sécurité (CSP, X-Frame-Options, nosniff…)
- Actuator limité à `health`, `info`, `prometheus`
- Image JRE, utilisateur non-root

## Lancer en local
```bash
mvn clean verify
mvn spring-boot:run
```

## Supervision (Prometheus + Grafana)
```bash
mvn clean package -DskipTests
docker build -t hadil5/shieldops .
cd monitoring
docker compose up -d
```
- Application : http://localhost:8080
- Prometheus : http://localhost:9090
- Grafana : http://localhost:3001 (dashboard 11378)

Auteur : Hadil Bouraoui, 5e Cybersécurité, EPI Digital School