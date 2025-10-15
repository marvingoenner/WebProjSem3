# Rezepte-Manager REST API – Dokumentation

---

## 1. Zweck der REST API

Die REST API dient dazu, die Rezepte und Zutaten zwischen dem Client und dem Server über das HTTP-Protokoll auszutauschen. Sie bietet standardisierte Endpunkte, mit denen Daten erstellt, abgerufen, aktualisiert und gelöscht werden können (CRUD-Operationen). Dabei wird in unserer Anwendung das JSON-Format als  Datenformat genutzt, wodurch die API plattformunabhängig und leicht verständlich bleibt. 

Die **Rezepte-Manager REST API** dient der Verwaltung von Rezepten und deren Zutaten. Sie bietet Funktionen zum Erstellen, Abrufen, Aktualisieren und Löschen von Rezepten und Zutaten.

---

## 2. Hauptfunktionalitäten

### Rezepte
- **Verwaltung von Rezepten**: Erstellen, Abrufen, Aktualisieren und Löschen.
- **Rezeptsuche**: Suchen von Rezepten anhand von Kriterien wie Name oder Nährwerten.
- **Ähnliche Rezepte finden**: Identifikation von Rezepten anhand von Zutaten.

### Zutaten
- **Zutatenverwaltung**: Hinzufügen, Aktualisieren, Abrufen und Löschen von Zutaten.
- **Integration in Rezepte**: Zutaten werden mit Rezepten verknüpft. Änderungen an Zutaten wirken sich direkt auf die Nährwerte der zugehörigen Rezepte aus.

---

# Beispiel UseCases als Sequenzdiagramm

Recipe Controller und Ingredient Controller sind in einem Controller implementiert, werden hier aber aus Gründen der Verständlichkeit in zwei verschiedenen Controllern dargestellt.

![UseCasesRecipeService](diagrams/Reciepe_RestApi_UseCase.jpg)

---

# 3. Schnittstellen-Dokumentation (Endpoint-Tabelle) 


|API-Gateway Endpunkte|Methode                       |Pfad|Beschreibung                                      |Parameter                              | Statuscode                                               |Header                                      |
|------------------------------------|-----------------------------|------|---------------------------------------------|------------------------------------|------------------------------------------------------|--------------------------------------------|
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|Recipe Endpunkte (RecipeService API)|                             |      |                                             |                                    |                                                      |                                            |
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|1                                   |GET                          |/api/recipes|Alle Rezepte abrufen                         |-                                   |200 OK, 401 Unauth.                                   |Authorization: Bearer {token}, UserID       |
|2                                   |GET                          |/api/recipes/{id}|Ein Rezept anhand seiner ID abrufen          |id (Pfadvariable)                   |200 OK, 401 Unauth., 404 Not Found                    |Authorization: Bearer {token}, UserID       |
|3                                   |POST                         |/api/recipes|Ein neues Rezept erstellen                   |Rezept-Objekt im Request-Body       |201 Created, 401 Unauth., 400 Bad Request          |Authorization: Bearer {token}, UserID       |
|4                                   |PUT                          |/api/recipes/{id}|Ein Rezept aktualisieren                     |id (Pfadvariable), Rezept-Objekt    |200 OK, 401 Unauth., 404 Not Found |Authorization: Bearer {token}, UserID       |
|5                                   |DELETE                       |/api/recipes/{id}|Ein Rezept lÃ¶schen                          |id (Pfadvariable)                   |204 No Content, 401 Unauth., 404 Not Found            |Authorization: Bearer {token}, UserID       |
|6                                   |GET                          |/api/recipes/search|Sucht Rezepte anhand von Kriterien           |Query-Parameter (name, ingredient)  |200 OK, 401 Unauth., 404 Not Found                    |Authorization: Bearer {token}, UserID       |
|Ingredients Endpunkte (RecipeService API)|                             |      |                                             |                                    |                                                      |                                            |
|ID                                  |HTTP-Methode                 |Endpunkt|Beschreibung                                 |Parameter                           |HTTP-Statuscode(s)                                    |HTTP Header                                 |
|7                                   |GET                          |/api/ingredients|Alle Zutaten abrufen                         |-                                   |200 OK, 401 Unauth.                                   |Authorization: Bearer {token}, UserID       |
|8                                   |GET                          |/api/ingredients/{id}|Eine Zutat anhand ihrer ID abrufen           |id (Pfadvariable)                   |200 OK, 401 Unauth., 404 Not Found                    |Authorization: Bearer {token}, UserID       |
|9                                   |POST                         |/api/ingredients|Eine neue Zutat erstellen                    |Ingredient-Objekt im Request-Body   |201 Created, 401 Unauth., 400 Bad Request          |Authorization: Bearer {token}, UserID       |
|10                                  |PUT                          |/api/ingredients/{id}|Eine bestehende Zutat aktualisieren          |id (Pfadvariable), Ingredient-Objekt|200 OK, 401 Unauth., 404 Not Found, |Authorization: Bearer {token}, UserID       |
|11                                  |DELETE                       |/api/ingredients/{id}|Eine Zutat lÃ¶schen                          |id (Pfadvariable)                   |204 No Content, 401 Unauth., 404 Not Found            |Authorization: Bearer {token}, UserID       |
---

# 4. Klassenbeschreibung

### 4.1 **Ingredient (Modellklasse)**

Die **Ingredient**-Klasse repräsentiert eine Zutat in einem Rezept.

- **Attribute:**
  - `id`: Eindeutige ID der Zutat (automatisch generiert).
  - `name`: Name der Zutat (z. B. "Butter").
  - `kcal`: Kalorien pro Einheit.
  - `fett`: Fettgehalt pro Einheit.
  - `kohlenhydrate`: Kohlenhydrate pro Einheit.
  - `zucker`: Zuckeranteil pro Einheit.
  - `eiweiss`: Eiweißgehalt pro Einheit.
  - `salz`: Salzgehalt pro Einheit.

- **Methoden:**
  - Getter und Setter für jedes Attribut.

---

### 4.2 **Recipe (Modellklasse)**

Die **Recipe**-Klasse repräsentiert ein Rezept und enthält Nährwerte, Beschreibung sowie die Liste der Zutaten.

- **Attribute:**
  - `id`: Eindeutige ID des Rezepts (automatisch generiert).
  - `name`: Name des Rezepts (z. B. "Pancake").
  - `description`: Beschreibung oder Anleitung für das Rezept.
  - `ingredients`: Liste von **Ingredient**-Objekten.
  - `kcal`: Gesamtkalorien des Rezepts (berechnet).
  - `fett`: Gesamter Fettgehalt (berechnet).
  - `kohlenhydrate`: Gesamte Kohlenhydrate (berechnet).
  - `zucker`: Gesamter Zuckeranteil (berechnet).
  - `eiweiss`: Gesamter Eiweißgehalt (berechnet).
  - `salz`: Gesamter Salzgehalt (berechnet).

---

### 4.3 **RecipeRepository (Repositoryklasse)**

Diese Klasse verwaltet die Speicherung von Rezepten.

- **Funktionen:**
  - **`findAll()`**: Gibt eine Liste aller gespeicherten Rezepte zurück.
  - **`findById(Long id)`**: Findet ein Rezept anhand seiner ID.
  - **`save(Recipe recipe)`**: Speichert ein neues Rezept.
  - **`update(Long id, Recipe updatedRecipe)`**: Aktualisiert ein bestehendes Rezept.
  - **`delete(Long id)`**: Löscht ein Rezept anhand der ID.

---

### 4.4 **IngredientRepository (Repositoryklasse)**

Diese Klasse verwaltet die Speicherung von Zutaten.

- **Funktionen:**
  - **`findAll()`**: Gibt eine Liste aller gespeicherten Zutaten zurück.
  - **`findById(Long id)`**: Findet eine Zutat anhand ihrer ID.
  - **`save(Ingredient ingredient)`**: Speichert eine neue Zutat.
  - **`update(Long id, Ingredient updatedIngredient)`**: Aktualisiert eine Zutat.
  - **`delete(Long id)`**: Löscht eine Zutat anhand ihrer ID.

---

### 4.5 **RecipeService (Serviceklasse)**

Die **RecipeService**-Klasse enthält die Geschäftslogik für die Verwaltung von Rezepten.

- **Funktionen:**
  - **`getAllRecipes()`**: Gibt eine Liste aller Rezepte zurück.
  - **`getRecipeById(Long id)`**: Ruft ein Rezept anhand seiner ID ab.
  - **`createRecipe(Recipe recipe)`**: Erstellt ein neues Rezept.
  - **`updateRecipe(Long id, Recipe updatedRecipe)`**: Aktualisiert ein Rezept.
  - **`deleteRecipe(Long id)`**: Löscht ein Rezept.
  - **`searchRecipes(...)`**: Filtert Rezepte basierend auf verschiedenen Kriterien.

---

### 4.6 **IngredientService (Serviceklasse)**

Die **IngredientService**-Klasse enthält die Geschäftslogik für Zutaten.

- **Funktionen:**
  - **`getAllIngredients()`**: Gibt eine Liste aller Zutaten zurück.
  - **`getIngredientById(Long id)`**: Ruft eine Zutat anhand ihrer ID ab.
  - **`createIngredient(Ingredient ingredient)`**: Erstellt eine neue Zutat.
  - **`updateIngredient(Long id, Ingredient updatedIngredient)`**: Aktualisiert eine Zutat.
  - **`deleteIngredient(Long id)`**: Löscht eine Zutat.

---

### 4.7 **RecipeController (Controllerklasse)**

Die **RecipeController**-Klasse definiert die REST-API-Endpunkte für Rezepte.

- **Endpunkte:**
  - **GET /api/recipes**: Ruft alle Rezepte ab.
  - **GET /api/recipes/{id}**: Ruft ein Rezept anhand seiner ID ab.
  - **POST /api/recipes**: Erstellt ein neues Rezept.
  - **PUT /api/recipes/{id}**: Aktualisiert ein Rezept.
  - **DELETE /api/recipes/{id}**: Löscht ein Rezept.
  - **GET /api/recipes/search**: Sucht Rezepte anhand von Kriterien.

---

### 4.8 **IngredientController (Controllerklasse)**

Die **IngredientController**-Klasse definiert die REST-API-Endpunkte für Zutaten.

- **Endpunkte:**
  - **GET /api/ingredients**: Ruft alle Zutaten ab.
  - **GET /api/ingredients/{id}**: Ruft eine Zutat anhand ihrer ID ab.
  - **POST /api/ingredients**: Erstellt eine neue Zutat.
  - **PUT /api/ingredients/{id}**: Aktualisiert eine Zutat.
  - **DELETE /api/ingredients/{id}**: Löscht eine Zutat.

---

## 5. Initialdaten (Mock-Daten)

Beim Start der Anwendung werden folgende Beispielrezepte und Zutaten geladen:

### Beispielrezepte
1. **Pancake**
2. **Waffle**
3. **Scrambled Eggs**
4. **Omelette**
5. **Grilled Cheese Sandwich**
6. **Veggie Scramble**
7. **Quesadilla**
8. **BBQ Chicken**

### Beispielzutaten
- **Salt**, **Sugar**, **Butter**, **Flour**, **Egg**, **Milk**, **Cheese**, **Tomato**, **Chicken**, **Spinach**, **Bell Pepper**, **Ham**, **Tortilla**.

---


# Abgrenzung

Der **RecipeService** ist auf die Verwaltung von Rezepten und Zutaten spezialisiert und bietet keine Funktionalitäten zur Benutzerverwaltung oder Authentifizierung. Diese Aufgaben werden in den anderen Services gehandhabt. Ebenso übernimmt der RecipeService keine Rezeptempfehlung. Diese Funktionalitäten sind im UserService zu finden.


# Learnings und Fazit

## Learnings

Folgendes konnte ich durch das erstellen der Rest API mitnhemen.
- Verständnis für HTTP-Methoden (GET, POST, PUT, DELETE).
- Nutzung von @RestController und @RequestMapping für Endpoints.
- Statuscodes (200 OK, 201 Created, 400 Bad Request, 404 Not Found).

- Validierung von JSON-Requests, z. B. @RequestBody für POST.
- Fehlerhandling mit ResponseEntity.status(HttpStatus.BAD_REQUEST).build().
- Erstellen von GET- & POST-Requests in Postman.
- Testen von Fehlerszenarien, z. B. Get mit Rezepten die es nicht gibt.
- Prüfen von Statuscodes und Response-Format.


---
Unteranderem konnte ich gelerntes aus den Übungen vertiefen.

- Verwendung von @Autowired für Dependency Injection.
- Aufbau einer mehrschichtigen Architektur (Controller → Service → Repository).

- Verwendung von Spring Boot Annotations (@Service, @Repository)

---
## Fazit

Die Entwicklung der Rezept-Manager REST API hat die Grundlage für die Verwaltung von Rezepten und deren Zutaten geschaffen. Die API ermöglicht grundlegende CRUD-Operationen (Create, Read, Update, Delete) und bietet darüber hinaus Funktionen zur Rezeptsuche nach verschiedenen Kriterien.
Ein Ziel war die Plattformunabhängigkeit durch das JSON-Datenformat sowie eine saubere Architektur mit einer klaren Trennung zwischen Controller, Service und Repository. Die Implementierung von Statuscodes (200 OK, 201 Created, 400 Bad Request, 404 Not Found) stellt sicher, dass Fehler korrekt behandelt und verständliche Rückmeldungen gegeben werden.
Durch die Nutzung von Spring Boot konnte die API effizient entwickelt und strukturiert aufgebaut werden. Besonders die Verwendung von Annotations (@RestController, @Service, @Repository, @Autowired) erleichterte die Implementierung und ermöglichte eine übersichtliche Code-Struktur.
Ein wesentlicher Lernaspekt war das Fehlerhandling. Durch Postman-Tests konnten typische Probleme wie ungültige Anfragen, nicht vorhandene Ressourcen oder falsche HTTP-Methoden identifiziert und behoben werden. 
Insgesamt konnte die API erfolgreich umgesetzt werden und bietet eine skalierbare Basis für zukünftige Erweiterungen. Die strukturierte Architektur und die Endpunkte sorgen für eine einheitliche und leicht erweiterbare Codebasis, die gut in größere Systeme integriert werden könnte. 
