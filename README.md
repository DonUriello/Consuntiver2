# Consuntiver2

Applicazione **Spring Boot** per la gestione dei consuntivi.

## Stack tecnologico

- Java 21
- Spring Boot 3.3.x
- Spring Web (MVC)
- Spring Security 6
- Thymeleaf (con integrazione Spring Security)
- Maven

## Struttura del progetto

```
src/
├── main/
│   ├── java/it/donuriello/consuntiver2/
│   │   ├── Consuntiver2Application.java   # main dell'applicazione
│   │   ├── config/
│   │   │   └── SecurityConfig.java        # sicurezza delle pagine
│   │   └── web/
│   │       └── HomeController.java        # controller delle pagine
│   └── resources/
│       ├── application.properties         # configurazione comune
│       ├── application-dev.properties     # profilo sviluppo
│       ├── application-prod.properties    # profilo produzione
│       ├── static/css/style.css
│       └── templates/                     # pagine Thymeleaf
│           ├── index.html
│           ├── login.html
│           └── home.html
└── test/
    └── java/it/donuriello/consuntiver2/
        └── Consuntiver2ApplicationTests.java
```

## Avvio

```bash
# Sviluppo (profilo dev attivo di default)
mvn spring-boot:run

# Produzione
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

L'applicazione parte su http://localhost:8080

## Sicurezza

La classe `SecurityConfig` gestisce l'accesso alle pagine:

- Pagine pubbliche: `/`, `/login`, risorse statiche (`/css`, `/js`, `/images`).
- Pagine `/admin/**`: richiedono ruolo `ADMIN`.
- Tutte le altre pagine richiedono l'autenticazione.

Utenti di esempio (in memoria — **da sostituire in produzione**):

| Utente | Password   | Ruoli        |
|--------|------------|--------------|
| user   | `password` | USER         |
| admin  | `admin`    | ADMIN, USER  |

> ⚠️ L'`InMemoryUserDetailsManager` è solo un punto di partenza per lo sviluppo.
> In produzione collegare un `UserDetailsService` basato su database.
