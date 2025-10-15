# **Angular HTTP SPA Dokumentation**

## **1. Einleitung**
Diese Dokumentation beschreibt die **Angular Single Page Application (SPA)**, die für die Verwaltung von **Rezepten**, **Zutaten** und **Benutzern** entwickelt wurde. Die Anwendung nutzt **REST** und **GraphQL** zur effizienten Datenabfrage und Kommunikation mit dem Backend.

## **2. Projektstruktur**

Das Projekt folgt der typischen **Angular CLI** Struktur:

```
angular-http/
│── src/
│   ├── app/
│   ├── assets/
│   ├── environments/
│── angular.json
│── package.json
│── tsconfig.json
│── README.md
```

### **Hauptkomponenten**

| **Datei/Ordner**             | **Beschreibung**                                         |
|------------------------------|---------------------------------------------------------|
| `src/app/`                   | Enthält die Hauptkomponenten der Anwendung             |
| `src/assets/`                | Statische Dateien wie Bilder oder CSS-Dateien         |
| `angular.json`               | Konfigurationsdatei für Angular                        |
| `package.json`               | Enthält Abhängigkeiten und Skripte                     |
| `tsconfig.json`              | TypeScript-Konfiguration                               |

---

## **3. Installation & Setup**

### **Voraussetzungen**
- **Node.js** (mindestens Version 16)
- **Angular CLI**

### **Installation**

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

## **4. Routing & Hauptkomponenten**

Die Anwendung nutzt das Angular `RouterModule`, um verschiedene Seiten bereitzustellen. Es wurde für jede von uns erstellte Komponente ein Pfad erstellt, außer für den Header, da dieser immer angezeigt wird. Die Routen unserer Komponenten sind folgende:

| **Route**                | **Beschreibung**                             |
|--------------------------|---------------------------------------------|
| `/login`                 | Login-Seite                                 |
| `/start`                 | Hauptseite nach dem Login                  |
| `/recipe-search`         | Rezept-Suche & Filterung                   |
| `/ingredient-search`     | Zutaten-Suche                              |
| `/recipe-management`     | Verwaltung von Rezepten                    |
| `/ingredient-management` | Verwaltung von Zutaten                      |
| `/favorites`             | Verwaltung von Favoriten                    |
| `/user-management`       | Benutzerverwaltung                          |

---

## **5. GraphQL API Anbindung**

Die Anwendung kommuniziert mit einer GraphQL API, um Daten aus dem Backend zu erhalten.

### **Datenabruf über GraphQL**

Statt klassischer REST-Endpoints nutzt die Anwendung **GraphQL-Queries**, um gezielt Daten vom Server abzurufen. Diese Abfragen werden dynamisch erstellt, basierend auf den ausgewählten Parametern der Nutzer.

### **Umgesetzte GraphQL-Queries**

| **GraphQL-Query**              | **Beschreibung**                                     |
|---------------------------------|-----------------------------------------------------|
| `searchRecipes`                 | Sucht nach Rezepten basierend auf Filterkriterien  |
| `getMostFavoriteRecipes`        | Ruft die beliebtesten Rezepte ab                   |
| `allUsers`                      | Listet alle Benutzer auf                           |

- `searchRecipes` bildet dabei Funktionalitäten von `allRecipes`, `getRecipes` und große Teile von `searchRecipesByUser` ab.
- `getMostFavoriteRecipes` und `allUsers` sind wichtig, um eine realitätsnahe Anwendung zu erzeugen.

Die Abfragen beinhalten Felder wie:
- ID, Name, Beschreibung
- Nährwerte (Kalorien, Fett, Kohlenhydrate, Zucker, Eiweiß, Salz)
- Liste der Zutaten (vom Backend übernommen)

---

## **6. REST API Anbindungen**

Neben GraphQL nutzt die Anwendung auch **REST-API Endpunkte**, um bestimmte Operationen durchzuführen.

| **HTTP-Methode** | **Endpunkt**            | **Beschreibung**                                    |
|------------------|------------------------|----------------------------------------------------|
| **GET/POST/PUT/DELETE** | `/api/users`       | Benutzer-Login, Registrierung und Benutzerverwaltung |
| **GET/POST/PUT/DELETE** | `/api/recipes`     | Alle Rezepte abrufen und verwalten                |
| **GET/POST/PUT/DELETE** | `/api/ingredients` | Alle Zutaten abrufen und verwalten                |

---

## **7. Authentifizierung & Autorisierung**

Die Anwendung nutzt einen **JWT-basierten Authentifizierungsmechanismus**, um sicherzustellen, dass nur registrierte Benutzer Zugriff auf bestimmte Routen haben.

### **Login/Logout-Prozess**
- Beim Login sendet die Anwendung Benutzername und Passwort an die API.
- Die API gibt ein JWT-Token und eine User-ID zurück.
- Diese Werte werden im Authentifizierungs-Service `auth.service.ts` gespeichert und für alle zukünftigen API-Anfragen als Header mitgesendet.
- Die Methode `logout()` in demselben Service entfernt die UserID und den Token aus dem Header.

### **Zugriffssteuerung**
- Nicht authentifizierte Nutzer haben nur Zugriff auf die Login-Seite.
- Normale Benutzer können Rezepte suchen, filtern und Favoriten verwalten.
- Administratoren können zusätzlich neue Benutzer anlegen, bearbeiten oder löschen.

---

## **8. Fehlerbehandlung**

Die Anwendung verfügt über eine strukturierte Fehlerbehandlung, um unerwartete Fehler abzufangen und dem Nutzer entsprechende Meldungen anzuzeigen.

| **Fehler**                           | **Lösung**                                                 |
|--------------------------------------|-----------------------------------------------------------|
| **API nicht erreichbar**             | Prüfen, ob der Server läuft (`ng serve` prüfen)          |
| **Falsche Login-Daten**              | Benutzername und Passwort erneut eingeben                |
| **GraphQL-Abfrage fehlschlägt**      | Prüfen, ob die Query korrekt formatiert ist              |
| **Keine Daten im Rezept-Filter**     | Filterkriterien anpassen, um Ergebnisse zu erhalten      |
| **Fehlgeschlagene Anfrage**          | Über `alert()` wird der Fehler angezeigt, ohne Absturz   |

Die **Fehlerbehandlung sorgt dafür, dass der Benutzer keine falschen Angaben machen kann**. Falls eine falsche Eingabe erfolgt, wird der Nutzer darüber informiert und kann erneut eine Auswahl treffen. **Das Programm stürzt nicht ab** und bleibt voll funktionsfähig.

---

## **9. Fazit & Erweiterungsmöglichkeiten**

Diese Angular-Anwendung bietet eine **effiziente, flexible und benutzerfreundliche** Verwaltung von Rezepten, Zutaten und Benutzern. Durch die Nutzung von **GraphQL** und **REST-APIs** wird eine gezielte Datenabfrage und Manipulation ermöglicht.

