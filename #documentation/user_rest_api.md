# User Service Dokumentation

## 1. Zweck des User Services  

Der **User Service** ist für die **Verwaltung von Benutzerdaten** innerhalb des Systems verantwortlich. Er ermöglicht das **Erstellen, Aktualisieren, Abrufen und Löschen von Benutzern** sowie die Verwaltung der Benutzeranmeldungen.  

Zur **Sicherheit** wird eine **JWT-Authentifizierung** verwendet, die nach erfolgreichem Login ein Token ausstellt, um API-Anfragen zu schützen.  

Zusätzlich können Benutzer eine **Favoritenliste für Rezepte** verwalten, indem sie Rezepte speichern und wieder entfernen.


-----
## 2. Hauptfunktionalitäten

### Benutzerverwaltung 

- **Erstellung und Verwaltung von Benutzern:** Benutzer können erstellt, aktualisiert und gelöscht werden.
- **Registrierung:** Neue Benutzer können registrieren
- **Login und Logout:** Benutzer können sich einloggen und ausloggen
- **Abruf von Benutzerinformationen:** Benutzer können nach ihrer ID abgerufen werden.
- **Anmelde- und Authentifizierungsfunktionen:** JWT-basierte Authentifizierung für sichere Anmeldeprozesse.

### Favoritenverwaltung

- **Hinzufügen von Rezepten zu Favoriten:** Benutzer können Rezepte ihrer Favoritenliste hinzufügen.
- **Löschen von Rezepten aus Favoriten:** Rezepte können aus der Favoritenliste entfernt werden.
- **Abrufen der Favoritenliste:** Benutzer können ihre gespeicherten Favoriten abrufen.

### Authentifizierung & Sicherheit

- **JWT-Authentifizierung:** Benutzer erhalten nach dem Login ein JWT-Token, das für alle nachfolgenden Anfragen erforderlich ist.
- **Token-Validierung:** Jeder API-Zugriff wird überprüft, ob der Benutzer ein gültiges Token besitzt.
-----
## 3. API-Endpunkte

| ID  | HTTP-Methode | Endpunkt                     | Beschreibung                        | Parameter                      | HTTP-Statuscode(s)                | HTTP Header                                |
| :-  | :-          | :-                            | :-                                 | :-                             | :-                                   | :-                                         |
| 1  | GET        | /api/users                    | Alle User abrufen                  | -                              | 200 OK                           | Authorization: Bearer {token}, UserID     |
| 2  | GET        | /api/users/{id}               | User anhand der ID abrufen         | id (Pfadvariable)             | 200 OK, 404 Not Found             | Authorization: Bearer {token}, UserID     |
| 3  | POST       | /api/users                    | Neuen User erstellen               | User-Objekt im Request-Body   | 201 Created, 400 Bad Request, 403 Forbidden | Authorization: Bearer {token}, UserID     |
| 4  | PUT        | /api/users/{id}               | Bestehenden User aktualisieren     | id (Pfadvariable), User-Objekt | 200 OK, 404 Not Found, 403 Forbidden | Authorization: Bearer {token}, UserID |
| 5  | DELETE     | /api/users/{id}               | User löschen                       | id (Pfadvariable)             | 204 No Content, 404 Not Found, 403 Forbidden | Authorization: Bearer {token}, UserID |
| 6  | POST       | /api/users/register           | Benutzer registrieren              | username, password (Request-Body) | 201 Created, 400 Bad Request, 403 Forbidden | - |
| 7  | POST       | /api/users/login              | User einloggen                     | username, password (Request-Body) | 200 OK, 403 Forbidden | - |
| 8  | POST       | /api/users/logout             | User ausloggen                     | -                              | 200 OK                               | Authorization: Bearer {token}, UserID     |
| 9  | POST       | /api/users/validate-token     | JWT Token validieren               | -                              | 200 OK                               | Authorization: Bearer {token}, UserID     |
| 10 | GET        | /api/users/{User-ID}favorites          | Abrufen der Rezept-Favoriten       | -                              | 200 OK, 404 Not Found             | Authorization: Bearer {token}, UserID     |
| 11 | POST       | /api/users/{User-ID}favorites/{Recipe-ID}         | Hinzufügen von Rezept-Favoriten   | -                              | 200 OK, 400 Bad Request, 404 Not Found  | Authorization: Bearer {token}, UserID     |
| 12 | DELETE     | /api/users/{User-ID}favorites/{Recipe-ID}         | Löschen von Rezept-Favoriten       | -                              | 200 OK, 404 Not Found             | Authorization: Bearer {token}, UserID     |


-----
## 4. JWT-Authentifizierung

Die API verwendet **JWT** zur Authentifizierung. Beim **Login** erhält der Benutzer einen Token, der in den **Authorization-Header** aller nachfolgenden Anfragen eingefügt werden muss:

**Header Beispiel:**
Authorization: Bearer <JWT-Token>


**4.1 Token-Generierung**

- Erfolgt beim Login und enthält die **User-ID** als sub (Subject).
- Gültigkeitsdauer: **24 Stunden**.
- Verschlüsselung erfolgt mit **HS256-Algorithmus**.

**4.2 Token-Validierung**

- Der Token wird bei jeder Anfrage geprüft.
- Falls gültig, wird die **User-ID** extrahiert.
- Falls ungültig oder abgelaufen, gibt der Server einen Fehlerstatus **401 (Unauthorized)** zurück.
-----
## 5. Fehlercodes

|**Statuscode**|**Bedeutung**|
| :- | :- |
|200 OK|Anfrage erfolgreich verarbeitet|
|201 Created|Benutzer wurde erfolgreich erstellt|
|204 No Content|Benutzer wurde erfolgreich gelöscht|
|400 Bad Request|Ungültige Anfrage oder fehlende Parameter|
|403 Forbidden|Fehlende Berechtigung für die angeforderte Aktion|
|404 Not Found|Benutzer oder Rezept nicht gefunden|



-----
## 6. Tests

Während der Entwicklung wurden umfangreiche Tests durchgeführt, um die Funktionalität der API sicherzustellen. Dazu gehörten unter anderem die Überprüfung der API-Endpunkte mit **Postman**, insbesondere für die Benutzerverwaltung, Authentifizierung und Favoritenverwaltung.

**Behandelte Fehlerfälle**

- **Fehlende Fehlerbehandlung bei nicht existierenden Benutzern:** Beim Abrufen einer Favoritenliste für eine nicht vorhandene Benutzer-ID wurde kein Fehler zurückgegeben. Dies wurde korrigiert, indem ein entsprechender **404 Not Found** Fehler ausgelöst wird.
- **Sicherstellung, dass keine doppelten Rezepte zu den Favoriten hinzugefügt werden können.**
- **Behandlung von ungültigen oder abgelaufenen JWT-Tokens** mit entsprechender **401 Unauthorized** Fehlermeldung.
- **Verbesserung der Fehlercodes** zur präzisen Rückmeldung bei ungültigen Anfragen.

Die API wurde nach diesen Anpassungen erneut getestet und die Korrekturen erfolgreich validiert.

-----

## 7. Mögliche Erweiterungen

- **Datenbank-Integration** für persistente Speicherung
- **Rollenbasierte Zugriffskontrolle (RBAC)** zur Verwaltung von Admin- und Nutzerrechten
- **Microservice-Integration** mit anderen Diensten wie dem API-Gateway oder dem Recipe-Service
- **User verwaltung des eigenen Users** man könnte noch integrieren, dass ein Nutzer sich selber aktualisieren und löschen kann. Momentan kann dies nur der Admin

----

## 8. Fazit  

Der **User Service** stellt eine zuverlässige und gut strukturierte REST-API zur **Verwaltung von Benutzerdaten und Favoritenlisten** bereit. Durch die Implementierung der **JWT-Authentifizierung** wird sichergestellt, dass nur autorisierte Benutzer Zugriff auf sensible Funktionen haben.  

Während der Entwicklung wurden zahlreiche **Tests** durchgeführt, um eine hohe Funktionalität und robuste Fehlerbehandlung zu gewährleisten. Besonders der Umgang mit **Fehlercodes** wie **404 Not Found, 403 Forbidden und 400 Bad Request** wurde optimiert, um präzisere Rückmeldungen an den Client zu geben. Zudem wurde sichergestellt, dass **Passwörter nicht offengelegt** werden und sensible Daten entsprechend geschützt bleiben.  

Zukünftige **Erweiterungen** wie die **Datenbank-Integration**, **rollenbasierte Zugriffskontrolle (RBAC)** und **bessere Self-Management-Funktionen für Benutzer** könnten den Service noch flexibler und leistungsfähiger machen. Die **Anbindung an weitere Microservices**, insbesondere das **API-Gateway** und den **Recipe-Service**, bietet weiteres Potenzial für eine **nahtlose Benutzererfahrung** in der Gesamtarchitektur des Systems.  

Insgesamt erfüllt der **User Service** erfolgreich die **Anforderungen an eine moderne Benutzerverwaltung** und kann als solide Basis für zukünftige Erweiterungen und Verbesserungen genutzt werden.  







