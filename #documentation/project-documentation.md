# Web-basierte Anwendungssysteme Projektarbeit 

### Projektarbeit 06.12.2024 - 14.02.2025

# Gruppenmitglieder
- **Mitglied 1:** Marvin Gönner  (Frontend: Angular und Konsole)
- **Mitglied 2:** Benedikt Urban (Backend: API-Gateway und GraphQL Service)
- **Mitglied 3:** Robin Schäfer  (Backend: RecipeService und Dokumentation)
- **Mitglied 4:** Jamie Weber    (Backend: UserService und Dokumentation)

---

# Einleitung

## Projektbeschreibung

Das Projekt im Modul webbasierte Anwendungssysteme sieht die Planung, Entwicklung und Umsetzung sowie Dokumentation einer webbasierten Anwendung nach der Microservices-Architektur vor. Inhaltlich haben wir uns für die Umsetzung eines Rezeptverwaltungssystems entschieden, welches verschiedene Funktionen und Dienste bereitstellt. Die Wahl fiel auf diese Umsetzung, da Rezepte und deren Zutaten durch die verschiedenen Inhalte und Nährwerte vielseitige Möglichkeiten zur Anwendung und Umsetzung bieten und die gesunde Ernährung ein aktuelles Thema ist.
## Aufgabenstellung
Die Aufgabenstellung sieht vor ein System aus verteilten Web Services zu erstellen welches ebenfalls ein API-Gateway implementiert. Vorgabe hierzu sind mindestens zwei unterschiedliche API Technologien (REST, GraphQL, gRPC) und zwei unterschiedliche Möglichkeiten der clientseitigen oder externen Anwendungsnutzung (Konsole, SPA, PWA etc.).


Für die Erfüllung der gegebenen Anforderungen haben wir uns für die API-Technologien REST und GraphQL entschieden, da sich verschiedene APIs zur Bereitstellung der Rezepte/Benutzer und GraphQL besonders für Filterfunktionen und kombinierte Abfragen eignet. Zudem soll auch eine Anmeldefunktion und eine daraus resultierende Sessionverwaltung implementiert werden, damit man sich als eigenständiger User anmelden, Rezepte aussuchen und speichern kann.


# Anforderungen an das System
Das Rezepteverwaltungssystem soll die folgenden Grundfunktionen und Zusatzfunktionen bereitstellen:
## Grundlegende Funktionalitäten
- Anwender können sich anmelden
- Anwender können Zutaten hinzufügen
- Anwender können aus Zutaten Rezepte erstellen
- Anwender haben Einsicht auf alle Rezepte
- Anwender können Zutaten bearbeiten und löschen
- Anwender können Rezepte bearbeiten und löschen

## Zusatzfunktionalitäten
- ⁠Rezepte zur persönlichen Favoritenliste hinzufügen 
- ⁠Ähnliche Rezepte anzeigen
- ⁠Nach Rezepten suchen mit Filterung
- ⁠⁠Beliebteste Rezepte anzeigen


## Projektplanung

# Allgemeines zur Projektplanung

Kurz nach Projektbeginn haben wir uns als Team zusammengesetzt und das Vorgehen unserer Arbeit besprochen. Dabei haben wir für jede Woche einen Meilenstein definiert, diesen in kleinere Aufgaben (Issues) unterteilt und den jeweiligen Teammitgliedern zugewiesen. Anschließend wurden diese Meilensteine in der GitHub-Roadmap veröffentlicht. Unser Ziel war es, die Meilensteine jeweils bis Sonntag einer Woche abzuschließen. Im Folgenden gehen wir näher auf die einzelnen Meilensteine ein und erläutern, welche sich im Laufe des Projekts verändert haben.

## Meilensteine zu Beginn des Projekts:

- **Projektplanung**
- **Entwurf und Architektur (Konzept/Schema)**
- **Prototyp (2 Wochen)**
- **Backend-Test/Frontend-Test**
- **Backendzusammenführung**
- **Backend und Frontend Z**
- **Abschluss/Bugfixing/Finalisierung der Dokumentation**

---

## Woche 1: Projektplanung

In der ersten Woche haben wir uns primär mit den Anforderungen des Projekts auseinandergesetzt. Jedes Teammitglied hat sich zunächst individuell eingearbeitet, bevor wir uns nach einigen Tagen zu einem Meeting trafen.

Das Hauptthema dieses Meetings war die **Projektplanung und die Aufteilung der einzelnen Aufgaben**. Diese wurden auch als Issues in der Roadmap festgehalten. In dieser Woche haben wir erste Ideen zur Projektlösung erarbeitet.

Ein weiteres zentrales Thema war die **Einrichtung von GitHub**. Gemeinsam haben wir die Repositories erstellt, Meilensteine definiert und Issues für die kommenden Wochen in der Roadmap festgehalten.

Zusätzlich begannen wir mit der Erstellung von Markdown-Dokumenten, um erste Konzepte der Teilkomponenten schriftlich festzuhalten.

---

## Woche 2: Entwurf/Architektur (Konzept/Schema)

In der zweiten Woche lag der Fokus auf den ersten Entwürfen. Die Teammitglieder, die für das Backend verantwortlich waren, entwarfen die ersten Services, insbesondere die Endpunkte und Schnittstellen, die in einer Markdown-Datei dokumentiert wurden. Dies ermöglichte von Anfang an eine bessere Übersicht für alle Beteiligten.

Marvin, der sich um das **Frontend** kümmerte, analysierte die Architektur der **Konsolenlogik** und erstellte ein Diagramm mit Hauptbefehlen und Logik. Zudem verschaffte er sich einen Überblick über die **Angular-Komponenten** und begann mit der Dokumentation der Endpunkte.

Das Hauptziel dieser Woche war, dass sich jedes Teammitglied intensiv mit seinem Verantwortungsbereich auseinandersetzt und erste Überlegungen schriftlich in den Markdown-Dokumenten festhält.

---

## Woche 3 und 4: Prototyp

In diesen beiden Wochen starteten wir mit der Programmierung und erstellten erste Prototypen unserer Services. Um jedem Teammitglied ausreichend Zeit zu geben, haben wir diese Wochen zusammengelegt.

Es wurden ein **User- und ein Rezeptservice** implementiert, die mit den grundlegenden Methoden zum Erstellen, Bearbeiten und Löschen von Nutzern und Rezepten ausgestattet wurden. Zudem erhielten diese Services eindeutige IDs. Zwar wurde an diesen Services später weitergearbeitet, jedoch war es wichtig, dass sie in ihrer Grundstruktur funktionierten, da das **API Gateway und das Frontend** auf diese Services angewiesen sind.

Zusätzlich wurde eine **JWT-Authentifizierung** für den User Service implementiert. Passende Endpunkte wurden erstellt, und es wurde diskutiert, wie diese mit dem API Gateway verbunden werden können.

Auch in **GraphQL** wurde eine grundlegende Struktur aufgebaut und der Resolver für die Kommunikation mit den REST-APIs vorbereitet.

Mit den ersten REST-Endpunkten konnte zudem der **Prototyp des API-Gateways** erstellt werden. Erste Tests in diesem Zusammenhang werden im Abschnitt „Tests“ näher erläutert.

Marvin vertiefte sich intensiv in Angular und die Konsolenentwicklung, um vorbereitet zu sein, sobald das Backend fertiggestellt ist. Es wurden erste kleinere Prototypen entwickelt.

---

## Planugsänderung: 

Ab dieser Woche haben wir unsere Planung geändert. Auf der rechten Seite des Pfeils sehen wir immer den alten Meilenstein und auf der linken Seite des Pfeils den neuen Meilenstein

---

## Woche 5: Backend-Zusammenführung → Backend-Test/Frontend-Test

Ab Woche 5 änderte sich unser ursprünglicher Plan. Die ursprünglich geplante Backend-Zusammenführung erwies sich als unnötig, da die einzelnen Services lediglich aufeinander abgestimmt und über das API Gateway geleitet werden mussten. Daher verwarfen wir dieses Ziel und fokussierten uns auf das Testen des Backends.

Ein zentrales Ziel dieser Woche war die Funktionsfähigkeit des Backends, insbesondere der JWT-Authentifizierung über das API Gateway. Jamie (User Service) und Benedikt (API Gateway) arbeiteten gemeinsam an der Initialisierung der JWT-Authentifizierung und der Kompatibilität zwischen User Service und API Gateway.

Im Frontend lag der Fokus auf der Angular-Entwicklung. Eine Login-Maske, ein Header und eine Startseite wurden erstellt. Da die Entwicklung des Angular-Prototyps sehr zeitaufwendig war, entschieden wir uns, die Konsolenentwicklung vorerst zurückzustellen.

---


## Woche 6: Backend- und Frontend-Zusammenführung → Systemtest + Dokumentation

Wir stellten fest, dass eine direkte Zusammenführung von Backend und Frontend nicht notwendig war, sondern dass beide lediglich kompatibel sein mussten. Daher konzentrierten wir uns auf die weitere Entwicklung des Angular-Frontends und die ersten Backend-Zugriffe. Eine erste Version einer Konsole wurde entworfen. Nach Änderungen im Backend musste vieles des Frontends neu entworfen werden, was zeitlich sehr aufwändig war und noch wichtige Implementiereungen im Frontend für die nöchste Woche offen lies.

Robin und Jamie widmeten sich intensiv der Dokumentation, da uns eine detaillierte Aufzeichnung des Projekts wichtig war. Diese half uns auch dabei, Fehler nachträglich zu analysieren.

Im **GraphQL-Service** wurden zusätzliche Queries erstellt, insbesondere kombinierte Queries für das Frontend.


## Woche 7: Bugfixing / Systemtest

In dieser Woche wurden umfassende Tests im Backend durchgeführt. Ziel war es, sicherzustellen, dass alle REST-Endpunkte korrekte Fehlercodes zurückgeben und dies entsprechend dokumentiert wird.

Im Frontend Angular wurden alle wichtigen Funktionalitäten bereitgestellt. Außerdem wurde viel optimiert und Bugs gefixt. Außerdem wurden wichtige Funktionalitäten in der Konsole integriert.

---

## Woche 8: Finalisierung und Präsentation

Der Code wurde finalisiert, strukturiert und kommentiert. Im Frontend wurden letzte Bugs behoben. Zudem planten wir in Meetings die Systemdemonstration und die Präsentation. Eine PowerPoint-Präsentation wurde erstellt, und die Dokumentation finalisiert. Wir haben uns zusammen getroffen, um das das Video mit Präsentation und Demonstration aufzunehmen. Wir haben im vorhinein ausreichend unsere Texte und Demonstration geübt und konnten somit Vorort problemlos mit dem Präsentieren starten. Wir haben am Ende einzelne Teile noch zusammengeschnitten und das Video direkt Vorort hochgeladen. Am Freitag wurde nochmal mit allen die Dokumentation durchgesprochen und kleine formale Anpassungen gemacht, um dann das Projekt abzuschließen.

---

## Learnings aus der Projektplanung

Rückblickend war eine der größten Herausforderungen die Aufteilung der Aufgaben. Die strikte Trennung von Backend- und Frontendentwicklung führte zu Wartezeiten, da das API Gateway auf die REST-Services und das Frontend auf das Backend warten musste.

In zukünftigen Projekten würden wir zunächst gemeinsam ein funktionierendes Backend entwickeln, wobei jeder ein eigenes Service-Modul übernimmt. Anschließend würden sich die Teammitglieder auf das Frontend konzentrieren, um Wartezeiten zu reduzieren und alle Teammitglieder gleichermaßen in Backend und Frontend einzubinden. Dies hätte außerdem zeitliche Einsparungen gebracht, da das Frontend erst bei fertigem Backend angefangen worden wäre. Bei unserem Projekt wurden teilweise Komponenten im Frontend umgesetzt, die dann nicht mehr von Nutzen waren, da das Backend neue Implementierungen hatte.

Trotz dieser Herausforderungen haben wir unsere Planung dynamisch angepasst und auf erkannte Probleme effektiv reagiert.


# Use Cases
## Use Cases für das Rezeptverwaltungssystem

### 1. Benutzerregistrierung und Anmeldung
**Als Benutzer möchte ich mich registrieren und anmelden, damit ich meine Favoriten verwalten und Rezepte speichern kann.**

#### **Akteure:**
- Benutzer (User)

#### **Ablauf:**
1. Ich gebe meinen gewünschten Benutzernamen und mein Passwort ein.
2. Das System speichert meine Benutzerdaten und bestätigt meine Registrierung.
3. Ich kann mich mit meinem Benutzernamen und Passwort anmelden.
4. Das System überprüft meine Anmeldedaten und generiert ein JWT-Token.
5. Ich erhalte das JWT-Token, das ich für zukünftige Anfragen nutzen kann.

#### **Schnittstellen:**
- `POST /api/users/register` → Benutzer registrieren
- `POST /api/users/login` → Benutzer einloggen (JWT-Token erhalten)

---

### 2. Rezept erstellen
**Als Benutzer möchte ich ein neues Rezept erstellen, damit ich es später wiederfinden und verwenden kann.**

#### **Akteure:**
- Benutzer (User)

#### **Ablauf:**
1. Ich gebe die Rezeptinformationen (Name, Zutaten, Beschreibung) ein.
2. Das System speichert das Rezept und generiert eine eindeutige Rezept-ID.
3. Das Rezept wird im Recipe Service gespeichert.
4. Das System gibt mir eine Bestätigung zurück.

#### **Schnittstellen:**
- `POST /api/recipes` → Neues Rezept erstellen

---

### 3. Rezept bearbeiten oder löschen
**Als Benutzer möchte ich ein Rezept bearbeiten oder löschen, um meine gespeicherten Rezepte aktuell zu halten.**

#### **Akteure:**
- Benutzer (User)

#### **Ablauf:**
1. Ich wähle ein Rezept zur Bearbeitung oder Löschung aus.
2. Das System prüft, ob ich berechtigt bin, das Rezept zu ändern.
   - Falls ich das Rezept bearbeiten möchte:
     1. Ich ändere die Rezeptdetails (Name, Zutaten, Beschreibung).
     2. Das System speichert meine Änderungen.
   - Falls ich das Rezept löschen möchte:
     1. Das Rezept wird aus der Datenbank entfernt.
     2. Das System gibt mir eine Bestätigung zurück.

#### **Schnittstellen:**
- `PUT /api/recipes/{id}` → Rezept bearbeiten
- `DELETE /api/recipes/{id}` → Rezept löschen

---

### 4. Favoritenverwaltung (Rezepte speichern und entfernen)
**Als Benutzer möchte ich Rezepte zu meiner Favoritenliste hinzufügen oder daraus entfernen, damit ich schnell auf meine Lieblingsrezepte zugreifen kann.**

#### **Akteure:**
- Benutzer (User)

#### **Ablauf:**
1. Ich rufe eine Liste von Rezepten ab.
2. Ich wähle ein Rezept aus und füge es meiner Favoritenliste hinzu.
   - Das System überprüft, ob das Rezept bereits in den Favoriten ist:
     - Falls nicht, wird es hinzugefügt.
     - Falls ja, gibt das System eine Fehlermeldung zurück.
3. Ich kann ein Rezept aus meinen Favoriten entfernen.
4. Das System gibt mir eine Bestätigung zurück.

#### **Schnittstellen:**
- `GET /api/users/{id}/favorites` → Favoriten abrufen
- `POST /api/users/{id}/favorites/{recipeId}` → Rezept als Favorit speichern
- `DELETE /api/users/{id}/favorites/{recipeId}` → Rezept aus Favoriten entfernen

---

### 5. Rezept suchen und filtern
**Als Benutzer möchte ich nach Rezepten suchen und sie filtern, um schnell die passenden Rezepte zu finden.**

#### **Akteure:**
- Benutzer (User)

#### **Ablauf:**
1. Ich gebe einen Suchbegriff oder Filterkriterien (z. B. Kategorie, Nähwerte) ein.
2. Das System durchsucht die gespeicherten Rezepte nach passenden Treffern.
3. Die passenden Rezepte werden mir als Liste zurückgegeben.

#### **Schnittstellen:**
- `POST /api/graphql` Query searchRecipes → Rezepte suchen
- `Details im JSON-Body`
  

---

### 6. Benutzerverwaltung durch Admin
**Als Admin möchte ich Benutzer verwalten (anzeigen, aktualisieren, löschen), um das System sicher zu halten und ungenutzte Konten zu entfernen.**

#### **Akteure:**
- Administrator (Admin)

#### **Ablauf:**
1. Ich melde mich mit einem Admin-Konto an.
2. Ich kann die Liste aller Benutzer abrufen.
3. Ich kann Benutzerinformationen aktualisieren oder Benutzer löschen.
4. Das System gibt mir eine Bestätigung zurück.

#### **Schnittstellen:**
- `GET /api/users` → Alle Benutzer abrufen
- `PUT /api/users/{id}` → Benutzer bearbeiten
- `DELETE /api/users/{id}` → Benutzer löschen

---

### 7. Authentifizierung & Token-Validierung
**Als Benutzer möchte ich sichergehen, dass meine Daten geschützt sind, indem mein Token bei jeder Anfrage überprüft wird.**

#### **Akteure:**
- Benutzer (User)
- API Gateway

#### **Ablauf:**
1. Ich sende eine Anfrage an das System mit dem JWT-Token im Header.
2. Das API-Gateway überprüft die Gültigkeit meines Tokens.
   - Falls das Token gültig ist:
     - Meine Anfrage wird an den richtigen Service weitergeleitet.
   - Falls das Token ungültig ist:
     - Das System gibt eine Fehlermeldung (`401 Unauthorized`) zurück.

#### **Schnittstellen:**
- `POST /api/users/validate-token` → Token validieren

---

## Zusammenfassung der Use Cases

| Use Case                           | Akteur(e)       | Relevante Endpunkte                      |
|------------------------------------|---------------|----------------------------------------|
| Registrierung & Login              | Benutzer      | `/api/users`, `/api/users/login`      |
| Rezept erstellen                   | Benutzer      | `/api/recipes`                        |
| Rezept bearbeiten/löschen          | Benutzer      | `/api/recipes/{id}`                   |
| Favoritenverwaltung                | Benutzer      | `/api/users/{id}/favorites`           |
| Rezept suchen & filtern            | Benutzer      | `/api/recipes/search`                 |
| Benutzerverwaltung (Admin)         | Administrator | `/api/users`, `/api/users/{id}`       |
| Authentifizierung & Token-Validierung | Benutzer, Gateway | `/api/users/validate-token` |

### REST-APIs:

![Beispielbild2](diagrams/UseCase_Recipe_and_User_Service.png)

### GraphQl:

![Beispielbild3](diagrams/UseCase_GraphQl.png)

## Überblick
Das System basiert auf einer modularen Microservices-Architektur, die folgende Hauptkomponenten umfasst:

## API-Gateway
- **Markdown API Gateway:** [Api-Gateway](api-gateway.md)
- **Funktion:** Dient als zentraler Verteilungspunkt für alle Anfragen.
- **Hauptaufgaben:**
  - Routing: Leitet Anfragen an die zuständigen Microservices weiter.
  - Authentifizierung: Übernimmt zentral die Authentifizierung für externe Anfragen mittels JWT-Token
  - CORS: Regelt den Cross-Origin-Zugriff für Browseranfragen (z. B. für Angular-Clients)
  - Protokollkonvertierung: Ermöglicht die Nutzung von GraphQL über REST für Clients ohne nativen GraphQL-Support
  - Logging: Protokolliert Authentifizierungsversuche, externe API-Zugriffe und interne Weiterleitungen zur Fehleranalyse und Debugging

## Rezept Service
- **Markdown Recipe Service:** [Rest-Api Recipe Service](rest_api.md)
- **Funktion:** Verarbeitet alle Vorgänge rund um Rezepte.
- **Hauptaufgaben:**
  - Erstellen, Bearbeiten, Löschen und Abrufen von Rezepten
  - Erstellen, Bearbeiten, Löschen und Abrufen von Zutaten  
  - Abfrage von Rezepten anhand von Kriterien
  - Berechnung der Nährwerte anhand der enthaltenen Zutaten

## Benutzer Service
- **Markdown User Service:** [Rest-Api User Service](user_rest_api.md)
- **Funktion:** - Verknüpfung von Benutzern mit ihren Rezepten.
- **Hauptaufgaben:**
  - Erstellen, Bearbeiten, Löschen und Abrufen von Benutzern
  - Bereitstellung der Authentifizierung mittels JWT Token
  - Verknüpfung von Benutzern mit ihren Rezepten

## GraphQL-Service
- **Markdown GraphQL Service:** [GraphQL Service](graphql.md)
- **Funktion:** Stellt Datenabfrage für Benutzer und Rezepte bereit.
- **Hauptaufgaben:**
  - Dynamische Abfragen von Rezepten und Benutzern nach spezifischen Datenfeldern
  - Flexible Suchfunktion für Rezepte mit dynamisch anpassbaren Kriterien
  - Kombinierte Abfragen für Benutzer- und Rezeptdaten in einer einzigen Anfrage
 
## Frontend
- **Markdown SPA Angular:** [Angular](angular.md)
- **Markdown Konsolenanwendung** [Konsole](console.md)
- **Funktion:** Benutzeroberfläche für Interaktionen mit dem System.
- **Hauptaufgaben:**
- SPA Angular: Darstellung und Verwaltung von Rezepten, Zutaten und Benutzerprofilen. Authentifizierung und Benutzerregistrierung mit einem benutzerfreundlichen Interface.
- Konsole: Darstellung von Rezepten, Zutaten und Benutzerprofilen. Umsetzung Authentifizierung und Benutzerführung mit interaktivem Menü.
 

# Architektur des Systems

![Beispielbild](diagrams/diagram.png)

# Architektur des Backends als Klassendiagram
![Klassendiagram](diagrams/Classdiagram.jpg)

---



# Bedienungsanleitung SPA Angular

1. **Node.js installieren:**
   - Download von [Node.js](https://nodejs.org)
   - Nach der Installation in der Konsole überprüfen:
     ```sh
     node --version
     ```

2. **Angular CLI installieren:**
   ```sh
   npm install -g @angular/cli
   ```

3. **Projektabhängigkeiten installieren:**
   ```sh
   npm install
   ```

4. **Projekt starten:**
   ```sh
   ng serve
   ```
   Danach ist die Anwendung unter http://localhost:4200 erreichbar.

---

# Bedienungsanleitung Konsole

### **Voraussetzungen**
- Java 17 oder höher
- Apache Maven

### **Projekt klonen & starten**
1. Repository klonen:
   ```sh
   git clone <repository-url>
   cd console
   ```

2. Abhängigkeiten installieren & Projekt bauen:
   ```sh
   mvn clean install
   ```

3. Anwendung starten:
   ```sh
   mvn exec:java -Dexec.mainClass="com.example.console.Main"
   ```

---

# Tests und Qualitätssicherung

Die Tests unseres Projekts wurden in mehreren Phasen durchgeführt, um sicherzustellen, dass die einzelnen Microservices korrekt funktionieren und reibungslos miteinander kommunizieren. Dabei kamen verschiedene Testmethoden und Werkzeuge wie Postman und Logging zum Einsatz.

## Einzeltests der REST-Services

Jeder Service wurde zunächst unabhängig getestet. Dies war möglich, da die einzelnen Services über unterschiedliche Ports laufen.
Zu Beginn, nach dem Erstellen der REST-Services, wurden zunächst alle Endpunkte auf ihre grundlegende Funktionalität getestet. Dabei traten vereinzelt kleine Fehler auf, die durch die Tests schnell erkannt und behoben werden konnten.
Außerdem wurden die Fehlercodes der einzelnen Endpunkte überprüft. Dabei fiel auf, dass einige Fehlercodes falsch verwendet bzw. vergessen wurden. Es wurden dann die entsprechenden Fehlercodes (z. B. `200 OK`, `201 Created`, `400 Bad Request`, `401 Unauthorized`, `404 Not Found`) korrekt eingebaut. Diese Fehlercodes sind detailliert in den einzelnen Dokumentationen der Services beschrieben.

Beim **User Service** wurde ebenfalls mit Postman ein Test zur Sicherheit und zum Datenschutz durchgeführt. Anfangs war es möglich, bei einer `GETALLUSERS`-Anfrage alle Passwörter einzusehen. Dadurch wären sensible Benutzerdaten unserer Kunden zugänglich gewesen. Dieses Problem wurde behoben, indem das Passwort beim Ausgeben der User auf `null` gesetzt wird.

## Tests GraphQL

Die Entwicklung des GraphQL-Services begann als Prototyp auf Basis der Schnittstellendokumentation des Recipe- und UserService. Da die Entwicklung zeitgleich mit den Services stattfand, mussten Änderungen an den DTO-Klassen sowohl in den Services als auch in GraphQL regelmäßig synchronisiert werden.

### Frühe Tests mit GraphiQL

Zu Beginn rief der GraphQL-Service die REST-APIs der einzelnen Services direkt über einen Resolver auf. Die Tests wurden hauptsächlich mit **GraphiQL** (`localhost:8083`) durchgeführt. Dadurch ließen sich Fehler im Schema, dem Service oder den Query-Mappings sowie den DTO-Klassen frühzeitig erkennen, da die Logs und Fehlermeldungen von GraphQL oft wertvolle Hinweise auf die Ursache des Problems lieferten.

### Umstellung auf API-Gateway

Im weiteren Verlauf wurde der GraphQL-Service so angepasst, dass er die Services nicht mehr direkt aufrief, sondern über das **API-Gateway** kommunizierte. Auch hier wurde weiterhin **GraphiQL** genutzt, um die interne Kommunikation im Backend zu testen. Dabei traten anfangs Probleme auf, da das Gateway auch interne Anfragen nach einer **Authentifizierung** verlangte. 

Die Lösung bestand darin, dass **GraphQL einen speziellen Header setzt**, der das Gateway anweist, diese Anfragen nicht auf einen Token zu prüfen.

### Externe Tests mit Postman

Da externe GraphQL-Anfragen nicht direkt über **GraphiQL** getestet werden konnten, weil dort ein **Token erforderlich** wäre, wurden diese stattdessen über **Postman** durchgeführt. Die meisten hier aufgetretenen Fehler waren allerdings nicht im GraphQL-Service selbst zu finden, sondern im **API-Gateway**. 

Um Probleme zu analysieren, konnte einfach geprüft werden, ob die gleichen Fehler auch bei internen Abrufen in **GraphiQL** auftraten.

### GraphiQL als Debugging-Tool
Insgesamt wurde **GraphiQL** nicht als Client, sondern als **Test- und Debugging-Tool** genutzt, um die interne Kommunikation und das Schema zu validieren. Für **externe Tests** erwies sich **Postman** als nützlich, insbesondere um die Fehlerquellen zwischen API-Gateway und GraphQL besser zu lokalisieren.


## Tests API Gateway


Zu Beginn wurde das **API-Gateway** fälschlicherweise mit **Spring Cloud Gateway** realisiert, wobei lediglich **Routen für die Weiterleitung von Anfragen** definiert wurden. Erst nach der **Prototyp-Phase des UserService** wurde das Gateway auf **manuelles Routing mit REST** umgestellt, sodass Anfragen gezielt geprüft, angepasst und weitergeleitet werden konnten.

### Probleme bei der Weiterleitung von Headern und Request-Bodies

Anfangs traten Probleme mit der **korrekten Weiterleitung von Headern und Request-Bodies** auf. Dank detaillierter **Debug-Logs** ließ sich jedoch der genaue Verlauf einer Anfrage nachverfolgen und Fehler konnten schnell identifiziert werden.

Ein besonders hartnäckiges Problem trat bei der **Token-Authentifizierung** auf:  
Der `"Bearer "`-Präfix wurde sowohl im **Gateway** als auch im **UserService** entfernt, was dazu führte, dass der Token falsch verarbeitet wurde. Erst durch gezielte Tests konnte dieses **doppelte Entfernen des Präfixes** identifiziert und behoben werden.

### Anpassungen der `/validate-token`-Methode

Ein weiteres Problem betraf die **Rückgabe der `/validate-token`-Methode** im **UserService**.  
Der **AuthFilter** erwartete hier einen **Response-Body mit der UserID**, um diese mit dem übergebenen `UserID`-Header zu vergleichen. Da der **AuthFilter nicht mit null-Werten umgehen konnte**, wurde `/validate-token` so angepasst, dass es bei ungültigen Tokens `-1L` zurückgibt. Dies war sinnvoll, da keine gültige **UserID existieren kann**, die diesen Wert annimmt (User-IDs beginnen bei `1`).

### Fehlerisolierung durch unabhängige Tests

Nachdem der **Recipe-, User- und GraphQL-Service** nach der Prototyp-Phase erstmals **unabhängig vom Gateway getestet** wurden, konnten viele Fehler schnell isoliert und behoben werden.

### Zugriffskontrolle und UserID-Header

Ein späteres Problem betraf die **Zugriffskontrolle**, die nur dem **Admin** das Erstellen, Ändern und Löschen von Benutzern (`POST`, `PUT`, `DELETE` auf `/api/users`) erlaubt. Hier wurde der **UserID-Header nicht korrekt vom AuthFilter weitergegeben**, wodurch der **GatewayController** diesen nicht auswerten konnte.  

Die **Logs zeigten**, dass der `UserID`-Header beim Controller `null` war, was die Ursache des Problems klärte.

### Testmethoden

Grundsätzlich wurde das **Gateway direkt über Postman** getestet. Falls Probleme mit **Angular oder der Browser-Konsole** auftraten, wurde versucht, diese in **Postman zu reproduzieren**.  

Dies funktionierte in nahezu allen Fällen, mit Ausnahme fehlender **CORS-Regeln**, die separat behoben werden mussten.


## Tests Frontend

SPA Angular: 
In Angular wurde insbesondere nach dem Erstellen neuer Funktionen die Seite überprüft und nach Fehlern durchsucht. 
Dabei wurden zahlreiche Logs erstellt, um über die Entwicklungstools jeden Schritt zu kontrollieren und Requests zu überprüfen. So war genau ersichtilich, wo Fehler auftraten und an welcher Stelle sie entstanden sind. Dadurch konnten sie im Code schnell behoben werden, da die genaue Fehlerquelle bekannt war. Fehlerbehebung ist in Angular auch sehr gut durch die verschiedenen Komponenten gelöst und Entwicklerfreundlich.

Konslenanwendung:
Die Konsolenanwendung und ihre Methoden wurden thematisch gegliedert, um auch hier einfach Fehler behandeln zu können. In der Konsolenanwendung kann der Benutzer außerdem keine falschen Eingaben machen, nur durch richtige Eingaben wird der Benutzer zu richtigen Punkten geleitet. Es werden so Eingabefehler umgangen. Logging und Debugging sorgte auch in der Konsole für optimale Fehleranalyse.

---

# Zukunftsperspektiven
Der UserService könnte dahingehend erweitert werden, dass nicht nur der Administrator, sondern auch der Nutzer selbst seine Daten eigenständig anpassen kann.
Ein Aspekt zur Verbesserung der Rezepte-REST API ist die Integration einer persistenten Datenbank, da derzeit alle Daten nur in einer In-Memory-HashMap gespeichert werden. Dies führt dazu, dass sämtliche neu erstellten Rezepte und Zutaten nach einem Neustart der Anwendung verloren gehen.
Das API Gateway könnte durch Caching und Load-Balancing optimiert werden, um die Skalierbarkeit zu verbessern und die Systemleistung effizienter zu gestalten.
Im Frontend könnte die Anwendung weiterentwickelt werden, sodass sie in mehreren Sprachen verfügbar ist. Zudem wäre es möglich, sämtliche Backend-Funktionalitäten vollständig in das Frontend zu integrieren.
Die Darstellung der Seiten in Angular könnte dynamischer gestaltet werden, sodass sich das Design flexibel an verschiedene Geräte und Bildschirmgrößen anpasst. Darüber hinaus könnte die Konsole visuell ansprechender und interaktiver gestaltet werden, beispielsweise durch eine erweiterte Interaktivität mittels Cursor-Interaktionen, um die Benutzererfahrung weiter zu verbessern.


