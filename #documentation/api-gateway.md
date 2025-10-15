# API Gateway Dokumentation

## 1. Einleitung  
Das API-Gateway übernimmt zentrale Aufgaben wie Routing, Authentifizierung, Fehlerbehandlung und die Weiterleitung von Anfragen an die zuständigen Microservices. Es verarbeitet CORS-Preflight-Anfragen, validiert JWT-Token und Benutzerberechtigungen und stellt standardisierte Fehlercodes bereit. Dadurch fungiert es als zentrale Schnittstelle zwischen Clients und den einzelnen Backend-Diensten. 

---

## 2. Architekturübersicht  
**Das API Gateway nimmt Anfragen entgegen und leitet diese an die Services weiter:**  

![API Gateway Architektur](diagrams/diagram.png)  

---

## 3. Funktionalität
Das API Gateway ist die zentrale Schnittstelle zwischen den Backend-Services und dem Client. Es ist zuständig für das Weiterleiten von Anfragen an die Services, also sowohl das externe als auch das interne Routing (innerhalb der Services des Backends), bietet Sicherheitsaspekte bzgl. der Behandlung von Anfragen (CORS) und ist zentral für die Authentifizierung von Anfragen zuständig. Zusätzlich übernimmt es die Protokollkonvertierung von REST zu GraphQL, falls Clients keine query-Anfragen senden können (bspw. Konsole). Die Funktionalitäten des API-Gateways lassen sich unterteilen in Routing, Authentifizierung, und Protokollkonvertierung. Diese werden technisch unterteilt in Filter- und Controllerlogik.

### 3.1 Routing  
**Das API Gateway besitzt generische Pfade für die Weiterleitung von Anfragen:**  

| **Pfad**               | **Methode** | **Weiterleitung zu**            | **Beschreibung**                  |
|------------------------|-------------|--------------------------------|----------------------------------|
| `http://localhost:8080/api/recipes`     | `{Methode}` | `http://localhost:8081/api/recipes`       | Weiterleitung für Rezepte        |
| `http://localhost:8080/api/ingredients` | `{Methode}` | `http://localhost:8081/api/ingredients`   | Weiterleitung für Ingredients    |
| `http://localhost:8080/api/users`       | `{Methode}` | `http://localhost:8082/api/users`         | Weiterleitung für Benutzer       |
| `http://localhost:8080/api/graphql`     | `POST`      | `http://localhost:8083/api/graphql`       | Führt GraphQL-Queries aus        |

**Internes Routing**

Der GraphQL-Service führt keine direkten CRUD-Operationen aus, sondern kombiniert Daten aus den REST-Services (RecipeService und UserService) zu dynamischen Abfragen. Dabei sendet der GraphQL-Service seine Anfragen über das API-Gateway, welches interne Anfragen ohne erneute Authentifizierungsprüfung weiterleitet. Da die Authentifizierung bereits beim initialen GraphQL-Aufruf durch das Gateway überprüft wurde, setzt der GraphQL-Service einen speziellen Header, der das API-Gateway anweist, keine weitere Prüfung des Authorization-Headers durchzuführen.
Ursprünglich war geplant, dass der GraphQL-Service direkt mit den REST-Services kommuniziert. Diese Architektur wurde jedoch verworfen, um eine zentrale Koordination aller internen und externen Anfragen durch das API-Gateway sicherzustellen. Dadurch bleibt die Routing- und Sicherheitslogik an einer zentralen Stelle gebündelt.

### 3.2 Filter und Cross-Origin Resource Sharing (CORS)   
**Abhängig von der Anfrage werden Regeln und Filter angewendet um Sicherheit zu gewährleisten oder interne Anfragen zu ermöglichen**  
Das API-Gateway überprüft zentral die eingehenden Anfragen, zur Weiterleitung kommt es nur wenn bestimmte Bedingungen erfüllt sind, die Bedingungen variieren je nach Anfrage, hierbei wird unterschieden nach:

| **Anfrageart**                       | **Beispiel**                      | **Angewandte Regel(n)**       |
|--------------------------------------|----------------------------------|------------------------------|
| **Externe Anfrage**                  | API-Zugriffe von Drittanwendungen | Authentifizierung     |
| **Externe Anfrage von Webbrowsern**  | Angular, React                   | Authentifizierung + CORS    |
| **Interne Anfrage**                  | GraphQL-Services innerhalb des Systems | Keine                      |

Die **Authentifizierung** ist für alle **externen Anfragen** erforderlich.  
Das **CORS-Regelwerk** wird hingegen nur auf **externe Anfragen von Webbrowsern** angewendet.

Das API-Gateway besitzt einen Filter (zzgl. Config) für die Authentifizierung von Anfragen. Wichtig hierbei ist, die Methode sowie den Inhalt einer Anfrage zu identifizieren. Beispielsweise werden Anfragen an http://localhost:8080/api/users/login immer ohne Authentifizierung weitergeleitet, da hier erstmalig der Token generiert wird und somit noch kein JWT-Token im Header vorhanden sein kann durch den Client. Außerdem ist die Behandlung von Preflight-Requests (OPTIONS-Anfragen durch z.B. Angular) ebenfalls wichtig, da OPTIONS Anfragen keine Authentifizierung benötigen werden diese abgefangen und dadurch direkt über das API-Gateway beantwortet, so wird verhindert, dass entweder ein Fehler ausgelöst wird da die nachgelagerten Services über keine CORS-Regeln verfügen und das API-Gateway bleibt zentral als Schnittstelle für Anfragen. Die CORS-Config ist aktuell nur für Anfragen aus einem lokalen Angular (Port 4200) freigegeben, alle eingehenden Methoden und Header sind erlaubt. Zusätzlich dürfen die Header "Authorization" und "UserID" durch den Client bearbeitet werden, um die Verwendung des Tokens und der eigenen UserID für den Client zu ermöglichen (exposedHeader).

### 3.3 Sicherheitsüberprüfung (Zugriffskontrolle)

Das API-Gateway stellt außerdem eine Zugriffskontrolle für den UserService bereit. Nur der Administrator mit UserID = 1, darf POST/PUT/DELETE auf den Pfad /api/users ausführen. Nach der Validierung, wird geprüft ob die UserID = 1 entspricht, sonst werden diese Methoden verweigert. Dies soll sicherstellen, dass Änderungen an Userdaten nur von dem Administrator durchgeführt werden können. Da das Gateway die Header Authorization und UserID überprüft, bietete es sich an, diese Kontrolle ebenfalls im Gateway auszuführen.

### 3.4 Protokollkonvertierung
Für Clients, welche keine direkte GraphQL-Anfrage senden können sondern beispielsweise nur mit REST arbeiten, stellt das Gateway eine Protokollkonvertierung von REST auf GraphQL bereit. Damit können REST-basierte Clients und Systeme ohne native GraphQL-Unterstützung auf die dynamischen Abfragen von GraphQL zugreifen.

### Ablauf der REST-zu-GraphQL-Konvertierung

| **Schritt** | **Aktion** | **Beschreibung** |
|------------|-----------|-----------------|
| 1 **REST-Anfrage senden** | Client sendet eine `POST`-Anfrage an `/api/restgraphql` | Die Anfrage enthält `operation`, `resource`, `variables`, `fields` als JSON-Body |
| 2 **Eingabevalidierung** | Das Gateway überprüft, ob `operationType`, `resource` und `fields` gültige Datentypen haben | Falls Werte fehlen oder falsch sind, gibt das Gateway `400 Bad Request` zurück |
| 3 **GraphQL-Query erstellen** | Das Gateway wandelt die REST-Daten in eine GraphQL-Anfrage um | Die `buildGraphQLQuery`-Methode generiert die Query mit den angegebenen Variablen |
| 4 **GraphQL-Anfrage senden** | Das Gateway leitet die generierte GraphQL-Query an den GraphQL-Service weiter | Die Anfrage wird mit `webClient.post()` an den GraphQL-Server gesendet |
| 5 **Antwort empfangen** | Der GraphQL-Service verarbeitet die Anfrage und gibt die Antwort zurück | Daten werden als JSON bereitgestellt |
| 6 **REST-kompatible Antwort zurückgeben** | Das Gateway gibt die GraphQL-Antwort unverändert als Response an den Client weiter | Der Client erhält eine JSON-Antwort im REST-Format |



## 4. Fehlerbehandlung  
Das Gateway stellt standardisierte Fehlercodes bereit:

| **Statuscode**        | **Bedeutung**                     | **Beschreibung**                                        |
|----------------------|---------------------------------|-------------------------------------------------------|
| `200 OK`            | Erfolg                         | Die Anfrage wurde erfolgreich verarbeitet.           |
| `400 Bad Request`   | Ungültige Anfrage             | Fehlerhafte Parameter oder ungültige Eingaben.       |
| `401 Unauthorized`  | Fehlende Authentifizierung   | Kein gültiger JWT-Token im `Authorization`-Header.  |
| `403 Forbidden`     | Fehlende Berechtigung        | Keine Berechtigung zum aufrufen der angeforderten Ressource |
| `404 Not Found`     | Ressource nicht gefunden     | Die angefragte URL oder Ressource existiert nicht.  |
| `405 Method Not Allowed` | Ungültige HTTP-Methode   | Anfrage verwendet eine nicht erlaubte HTTP-Methode. |
| `500 Internal Server Error` | Serverfehler          | Ein unerwarteter Fehler ist aufgetreten.            |
| `502 Bad Gateway`   | Fehlerhafte Weiterleitung    | Ein nachgelagerter Service hat keine Antwort gegeben oder ist nicht erreichbar. |


**Verhalten des Gateways bei Fehlern**

Das Gateway überprüft eingehende Anfragen und gibt die oben definierten Fehlercodes zurück, wenn zentrale Richtlinien (z. B. Authentifizierung, gültige HTTP-Methoden) nicht erfüllt sind.
Sobald eine Anfrage jedoch authentifiziert ist und die Weiterleitungsbedingungen erfüllt, wird sie direkt an den entsprechenden Microservice weitergeleitet. Die Antwort des Zielservices wird dann unverändert an den Client zurückgegeben.

Beispiel:

Eine Anfrage an HTTP GET /api/recipes/51 mit korrekten Headern (Authorization + UserID) wird vom Gateway an den RecipeService weitergeleitet. Falls das Rezept mit der ID 51 nicht existiert, gibt der RecipeService eine 404 Not Found-Antwort zurück, die das Gateway direkt an den Client weiterleitet.
Das Gateway behandelt also nur zentrale Fehler, während inhaltliche Fehler direkt von den jeweiligen Microservices verarbeitet und weitergegeben werden. Dadurch bleibt die Architektur flexibel und die Funktionalität der Microservices wird optimal genutzt.


## 5. Logging

Außerdem werden alle Vorgänge, insbesondere Authentifizierung und Routing geloggt (DEBUG) um eine verbesserte Fehlersuche betreiben zu können. Hier ein beispielhafter Auszug aus einem Login mit anschließender GraphQL Abfrage über Postman:

| **Zeitstempel** | **Log-Level** | **Aktion** | **Details** |
|----------------|--------------|------------|-------------|
| `[DEBUG]` | `POST` | `"/api/users/login"` | |
| `[DEBUG]` | `Mapped to` | `GatewayController#forwardToUserService` | |
| `[DEBUG]` | `Request Body:` | | `{ "username": "admin", "password": "password" }` |
| `[DEBUG]` | `Forwarding USERS request` | `→ http://localhost:8082/api/users/login` | |
| `[DEBUG]` | `Response 200 OK` | | `{"message":"Login successful"}` |
| `[DEBUG]` | `POST` | `"/api/graphql"` | |
| `[DEBUG]` | `Authorization Header:` | | `Bearer <JWT_TOKEN>` |
| `[DEBUG]` | `UserID Header:` | | `1` |
| `[DEBUG]` | `Forwarding GraphQL request` | `→ http://localhost:8083/graphql` | |
| `[DEBUG]` | `Request Body:` | | `{ "query": "query MyQuery { allRecipes { eiweiss description fett id } }" }` |
| `[DEBUG]` | `GraphQL-Service empfängt Anfrage` | `und ruft RecipeService über API-Gateway auf` | |
| `[DEBUG]` | `GET` | `"/api/recipes"` | `→ Gateway` |
| `[DEBUG]` | `Forwarding RECIPES request` | `→ http://localhost:8081/api/recipes` | |
| `[DEBUG]` | `RecipeService verarbeitet Anfrage` | | |
| `[DEBUG]` | `Response 200 OK` | | `[{"id":1, "name":"Pancake", "eiweiss":27.4, "fett":10, "kcal":1665}]` |
| `[DEBUG]` | `API Gateway empfängt Antwort von RecipeService` | `und leitet sie an GraphQL weiter` | |
| `[DEBUG]` | `GraphQL verarbeitet die Antwort` | `und strukturiert sie gemäß Query` | |
| `[DEBUG]` | `Response 200 OK` | | `{"data":{"allRecipes":[{"eiweiss":27.4, "description":"Pancake", "fett":10}]}}` |


## 6. Schnittstellen-Dokumentation (Endpoint-Tabelle) 


|API-Gateway Endpunkte|FIELD2                       |FIELD3|FIELD4                                       |FIELD5                              |FIELD6                                                |FIELD7                                      |
|------------------------------------|-----------------------------|------|---------------------------------------------|------------------------------------|------------------------------------------------------|--------------------------------------------|
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|Recipe Endpunkte (RecipeService API)|                             |      |                                             |                                    |                                                      |                                            |
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|1                                   |GET                          |/api/recipes|Alle Rezepte abrufen                         |-                                   |200 OK, 401 Unauth.                                   |Authorization: Bearer {token}, UserID: {id}       |
|2                                   |GET                          |/api/recipes/{id}|Ein Rezept anhand seiner ID abrufen          |id (Pfadvariable)                   |200 OK, 401 Unauth., 404 Not Found                    |Authorization: Bearer {token}, UserID: {id}        |
|3                                   |POST                         |/api/recipes|Ein neues Rezept erstellen                   |Rezept-Objekt im Request-Body       |201 Created, 401 Unauth., 400 Bad Request          |Authorization: Bearer {token}, UserID: {id}        |
|4                                   |PUT                          |/api/recipes/{id}|Ein Rezept aktualisieren                     |id (Pfadvariable), Rezept-Objekt    |200 OK, 401 Unauth., 404 Not Found |Authorization: Bearer {token}, UserID: {id}        |
|5                                   |DELETE                       |/api/recipes/{id}|Ein Rezept lÃ¶schen                          |id (Pfadvariable)                   |204 No Content, 401 Unauth., 404 Not Found            |Authorization: Bearer {token}, UserID: {id}        |
|6                                   |GET                          |/api/recipes/search|Sucht Rezepte anhand von Kriterien           |Query-Parameter (name, ingredient)  |200 OK, 401 Unauth., 404 Not Found                    |Authorization: Bearer {token}, UserID: {id}        |
|Ingredients Endpunkte (RecipeService API)|                             |      |                                             |                                    |                                                      |                                            |
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|7                                   |GET                          |/api/ingredients|Alle Zutaten abrufen                         |-                                   |200 OK, 401 Unauth.                                   |Authorization: Bearer {token}, UserID: {id}        |
|8                                   |GET                          |/api/ingredients/{id}|Eine Zutat anhand ihrer ID abrufen           |id (Pfadvariable)                   |200 OK, 401 Unauth., 404 Not Found                    |Authorization: Bearer {token}, UserID: {id}        |
|9                                   |POST                         |/api/ingredients|Eine neue Zutat erstellen                    |Ingredient-Objekt im Request-Body   |201 Created, 401 Unauth., 400 Bad Request          |Authorization: Bearer {token}, UserID: {id}        |
|10                                  |PUT                          |/api/ingredients/{id}|Eine bestehende Zutat aktualisieren          |id (Pfadvariable), Ingredient-Objekt|200 OK, 401 Unauth., 404 Not Found, |Authorization: Bearer {token}, UserID: {id}        |
|11                                  |DELETE                       |/api/ingredients/{id}|Eine Zutat lÃ¶schen                          |id (Pfadvariable)                   |204 No Content, 401 Unauth., 404 Not Found            |Authorization: Bearer {token}, UserID: {id}        |
|User Endpunkte (UserService API)    |                             |      |                                             |                                    |                                                      |                                            |
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|12                                  |GET                          |/api/users|Alle User abrufen                            |-                                   |200 OK, 401 Unauth.                                   |Authorization: Bearer {token}, UserID: {id}        |
|13                                  |GET                          |/api/users/{id}|User anhand der ID abrufen                   |id (Pfadvariable)                   |200 OK, 401 Unauth., 404 Not Found                    |Authorization: Bearer {token}, UserID: {id}        |
|14                                  |POST                         |/api/users|Neuen User erstellen                         |User-Objekt im Request-Body         |201 Created, 401 Unauth., 403 Forbidden|Authorization: Bearer {token}, UserID: {id}        |
|14                                  |POST                         |/api/users/register|Neuen User registrieren                         |User-Objekt im Request-Body         |201 Created|   |
|15                                  |PUT                          |/api/users/{id}|Bestehenden User aktualisieren               |id (Pfadvariable), User-Objekt      |200 OK, 401 Unauth., 404 Not Found, 403 Forbidden|Authorization: Bearer {token}, UserID: {id}        |
|16                                  |DELETE                       |/api/users/{id}|User lÃ¶schen                                |id (Pfadvariable)                   |204 No Content, 401 Unauth., 404 Not Found, 403 Forbidden|Authorization: Bearer {token}, UserID: {id}        |
|17                                  |POST                         |/api/users/login|User einloggen                               |username, password (Request-Body)   |200 OK, 403 Forbidden                    |-                                           |
|18                                  |POST                         |/api/users/logout|User ausloggen                               |-                                   |200 OK                                  |Authorization: Bearer {token}, UserID: {id}        |
|19                                  |POST                         |/api/users/validate-token| JWT Token validieren                             |-                                   |200 OK, 401 Unauth.                                  |Authorization: Bearer {token}, UserID: {id}        |
|20                                  |GET                         |/api/users/{id}/favorites|Abrufen der Rezept-Favoriten                             |-                                   |200 OK, 401 Unauth., 404 Not Found                                 |Authorization: Bearer {token}, UserID: {id}        |
|21                                  |POST                         |/api/users/{id}/favorites|Hinzufügen von Rezept-Favoriten                                |-                                   |200 OK, 401 Unauth., 404 Not Found                                 |Authorization: Bearer {token}, UserID: {id}        |
|22                                  |DELETE                         |/api/users/{id}/favorites/{id}| Löschen von Rezept-Favoriten                                |-                                   |200 OK, 401 Unauth., 404 Not Found                                 |Authorization: Bearer {token}, UserID: {id}        |
|GraphQL (GraphQL API)               |                             |      |                                             |                                    |                                                      |                                            |
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|23                                  |POST                         |/api/graphql|GraphQL-Anfragen                             |GraphQL-Query im Request-Body       |200 OK, 401 Unauth.                                   |Authorization: Bearer {token}, UserID: {id}        |
|24                                  |POST                         |/api/restgraphql|GraphQL-Anfragen                             |REST-GraphQL-Query im Request-Body       |200 OK, 401 Unauth.                                   |Authorization: Bearer {token}, UserID: {id}        |
|Options-Endpunkt                    |                             |      |                                             |                                    |                                                      |                                            |
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|25                                  |OPTIONS                      |*     |CORS Preflight Request                       |-                                   |204 No Content                                        |Keine Header erforderlich (CORS API Gateway)|

### 7. GraphQL API  

**Die GraphQL-Schnittstelle bietet kombinierte Abfragen an, die Daten aus dem RecipeService und UserService verknüpfen.**

---

### **Dynamische Abfragen, Kombinierte Abfragen (User und Rezepte) mittels GraphQL**

Da GraphQL nur den Endpunkt /graphql bereitstellt geht aus dem Endpunkt selbst nicht die genaue Funktionalität hervor, da die Queries bei Anfragen im Body übermittelt werden, der Vollständigkeit halber werden diese daher auch hier einmal aufgeführt.

| **Operation**                 | **Typ**     | **Beschreibung**                                     | **Beispiel-Query**                              |
|-------------------------------|-------------|-----------------------------------------------------|-----------------------------------------------|
| `allRecipes`                  | Query       | Ruft alle verfügbaren Rezepte ab                    | ```graphql<br>{ allRecipes { id, name, kcal } }``` |
| `getRecipe`                   | Query       | Ruft ein Rezept basierend auf der ID ab             | ```graphql<br>{ getRecipe(id: 1) { id, name, ingredients } }``` |
| `allUsers`                    | Query       | Gibt eine Liste aller Benutzer zurück               | ```graphql<br>{ allUsers { id, username } }``` |
| `getUserById`                 | Query       | Ruft einen Benutzer anhand seiner ID ab             | ```graphql<br>{ getUserById(id: 1) { id, username, recipes } }``` |
| `searchRecipeIDsByUser`        | Query       | Ruft die Rezept-IDs eines Benutzers ab              | ```graphql<br>{ searchRecipeIDsByUser(userId: 1) }``` |
| `searchRecipesByUser`         | Query       | Sucht Rezepte eines Benutzers                       | ```graphql<br>{ searchRecipesByUser(userId: 1) { id, name, kcal } }``` |
| `getUsersWithRecipesAndIngredients` | Query | Ruft Benutzer mit ihren Rezepten und Zutaten ab     | ```graphql<br>{ getUsersWithRecipesAndIngredients { user { id, username }, recipes { id, name, ingredients } } }``` |
| `getUsersWithSimilarRecipes`  | Query       | Findet Benutzer mit ähnlichen Rezepten              | ```graphql<br>{ getUsersWithSimilarRecipes(userId: 1) { id, username } }``` |
| `getMostFavoriteRecipes`      | Query       | Ruft die am häufigsten verwendeten Rezepte ab       | ```graphql<br>{ getMostFavoriteRecipes(amount: 5) { id, name, kcal } }``` |
| `searchRecipes`               | Query       | Sucht nach Rezepten basierend auf Kriterien         | ```graphql<br>{ searchRecipes(name: "Salad", minKcal: 100) { id, name, kcal, protein } }``` |

---

## 8. Erweiterungsmöglichkeiten für das API-Gateway  

- **Caching**, um häufig genutzte Daten zwischenzuspeichern und die Antwortzeiten zu verkürzen  
- **Load Balancing**, um Anfragen gleichmäßig auf mehrere Instanzen zu verteilen und die Verfügbarkeit zu erhöhen  
- **Monitoring**, um die Systemleistung zu überwachen und Fehler frühzeitig zu erkennen  
- **Rate Limiting**, um übermäßige Anfragen zu begrenzen und die Stabilität des Systems zu gewährleisten  



## 9. Fazit  

Das API-Gateway stellt eine zentrale Komponente für die Kommunikation zwischen Clients und Microservices dar. Durch Funktionen wie Routing, Authentifizierung, Protokollkonvertierung, Zugriffskontrolle und Fehlerbehandlung verbessert es die Sicherheit und Effizienz der Anfragen.  

Zukünftige Erweiterungen könnten die Leistung und Skalierbarkeit weiter optimieren. Dazu gehören unter anderem der Einsatz von Caching, Load Balancing und Monitoring, um die Systemstabilität zu erhöhen. Sicherheitsmaßnahmen wie erweiterte Zugriffskontrollen und API-Rate-Limits könnten weiter ausgebaut werden.  

Ebenso könnte die Unterstützung weiterer Protokolle wie gRPC oder WebSockets das Gateway flexibler machen.  

Das API-Gateway bleibt damit eine zentrale und ausbaufähige Schnittstelle für zukünftige Entwicklungen.  

