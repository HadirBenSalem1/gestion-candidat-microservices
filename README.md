# TP Microservices : Gestion Candidat

Le TP complet des 4 guides (Discovery, Gateway, Communication, Config),
appliqué à la gestion des candidats.
Spring Boot 3.5.6, Spring Cloud 2025.0.0, Java 17, Lombok.

| Projet         | Port        | Rôle (équivalent dans le guide)                                   |
|----------------|-------------|-------------------------------------------------------------------|
| config-server  | 9999        | Config Server `@EnableConfigServer`                               |
| config-repo    | (dossier)   | Fichiers de configuration de tous les MS                          |
| eureka-server  | 8761        | Discovery Server `@EnableEurekaServer`                            |
| ms-candidat    | 8081 (+8083)| = ms-student-service : CRUD des candidats                         |
| ms-job         | 8082        | Gestion des jobs (état disponible oui/non)                        |
| ms-candidature | 8084        | = ms-reservation-service : appelle ms-candidat et ms-job (Feign)  |
| gateway        | 9000        | API Gateway réactive : routes explicites + Discovery Locator      |

## Ouvrir dans IntelliJ
File > Open > dossier `Gestion-Candidat`. Si un projet n'a pas le carré bleu :
clic droit sur son `pom.xml` > **Add as Maven Project**. Puis **Reload All Maven Projects**.
Lombok : Settings > Build > Compiler > Annotation Processors > cocher **Enable annotation processing**.

## Ordre de démarrage
1. **ConfigServerApplication** → http://localhost:9999/ms-candidat/default affiche la config
2. **EurekaServerApplication** → http://localhost:8761
3. **MsCandidatApplication**, **MsJobApplication**, **MsCandidatureApplication**
4. **GatewayApplication**
5. Dans Eureka : CONFIGSERVER, GATEWAY, MS-CANDIDAT, MS-JOB, MS-CANDIDATURE en **UP**

Toutes les requêtes de test sont dans `requests.http`.

---
## TP 1 : Discovery Server (Eureka)
- `eureka-server` : `@EnableEurekaServer`, `register-with-eureka=false`, `fetch-registry=false`.
- Les MS sont clients Eureka (dépendance `spring-cloud-starter-netflix-eureka-client`,
  `register-with-eureka=true`, `fetch-registry=true` dans `config-repo/application.properties`).

**2e instance de ms-candidat** : Run > Edit Configurations > + > Spring Boot,
Name `ms-candidat2`, Main class `MsCandidatApplication`,
Program arguments `--server.port=8083`.
Eureka affiche alors MS-CANDIDAT **UP (2)**.
Chaque instance a sa propre base H2 : les données ne sont pas partagées.

## TP 2 : Gateway
Routes explicites (dans `config-repo/gateway.properties`) :
| URL Gateway                          | Transmis à                        |
|--------------------------------------|-----------------------------------|
| http://localhost:9000/api/candidats  | lb://MS-CANDIDAT → /candidats     |
| http://localhost:9000/api/jobs       | lb://MS-JOB → /jobs               |
| http://localhost:9000/api/candidatures | lb://MS-CANDIDATURE → /candidatures |
| http://localhost:9000/statique/candidats | http://localhost:8081 (routage statique) |

Discovery Locator (`locator.enabled=true`) :
http://localhost:9000/ms-candidat/candidats , http://localhost:9000/ms-job/jobs

Routes chargées : http://localhost:9000/actuator/gateway/routes
Variante Java : `GatewayConfig` (profil `java`).

## TP 3 : Communication OpenFeign + Resilience4j
`ms-candidature` vérifie que le candidat et le job existent **avant** de créer la candidature,
sans connaître leur adresse (Eureka).
- `@EnableFeignClients` sur la classe principale
- `CandidatClient` : `@FeignClient(name = "ms-candidat")`, sans url
- `Candidat` et `Job` : DTO (`@JsonIgnoreProperties(ignoreUnknown = true)`), pas d'entité JPA
- `Candidature` : `candidatId` et `jobId` = simples références, pas de `@ManyToOne`
- Timeouts et logs Feign : `config-repo/ms-candidature.properties`

Tests :
- `POST /candidatures?candidatId=1&jobId=1&dateCandidature=2026-12-07` → estValide = true
- `jobId=2` (poste non disponible) → estValide = false
- `candidatId=99` → **404** « Candidat introuvable : id = 99 »
- Load balancing : lancer ms-candidat sur 8081 et 8083, appeler plusieurs fois
  `GET http://localhost:8084/candidatures/instance-test` → le port alterne (round robin).

**Circuit Breaker** (`CandidatService`) :
`@CircuitBreaker(name = "candidatService", fallbackMethod = "candidatParDefaut")`.
Arrêter ms-candidat (les 2 instances), puis créer une candidature :
la réponse arrive quand même, avec un candidat fictif (`cin = "Fictitious number"`)
et `estValide = false`. Pas de panne en cascade.
État du circuit : http://localhost:8084/actuator/health (section circuitBreakers).

## TP 4 : Config Server
- `config-repo/application.properties` : configuration **commune** (Eureka, actuator, logs)
- `config-repo/ms-candidat.properties`, `ms-job.properties`, `ms-candidature.properties`,
  `gateway.properties` : configuration **spécifique** (nom = `spring.application.name`)
- Chaque MS garde seulement : nom, port, `spring.cloud.config.enabled=true`,
  `spring.config.import=optional:configserver:http://localhost:9999`

Voir la config servie : http://localhost:9999/application/default ,
http://localhost:9999/ms-candidat/default

**Configuration à chaud** :
1. `GET http://localhost:8081/config/message`
2. Modifier `app.message` dans `config-repo/ms-candidat.properties`, enregistrer
3. `POST http://localhost:8081/actuator/refresh`
4. Re-`GET /config/message` : nouveau message, sans redémarrer (`@RefreshScope`)

**Variante Git (comme le guide)** : copier `config-repo` dans `D:\config-repo`, puis
`git init`, `git add .`, `git commit -m "Initial commit"`, et dans
`config-server/.../application.properties` activer `spring.cloud.config.server.git.uri=file:///D:/config-repo`
(et commenter les 2 lignes `native`). Après une modification : `git commit` puis refresh.

**Si le Config Server ne trouve pas les fichiers** : Run > Edit Configurations >
ConfigServerApplication > Working directory = le dossier `config-server`.
