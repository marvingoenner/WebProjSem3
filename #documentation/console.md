# **Java Maven Konsolenanwendung**

## **1. Einleitung**
Diese **Java Maven Konsole** ermöglicht die Verwaltung von **Rezepten**, **Zutaten** und **Benutzerdaten**. 
Die Anwendung stellt eine interaktive Menüführung bereit und kommuniziert mit einer REST-API über HTTP-Requests.

## **2. Projektstruktur**

Das Projekt ist nach dem klassischen Maven-Standard aufgebaut:

```
console/
│── src/main/java/com/example/console/
│   ├── Main.java
│   ├── LoginService.java
│   ├── Ingredient.java
│   ├── Recipe.java
│── pom.xml
│── README.md
```

### **Hauptkomponenten**

| **Datei**                  | **Beschreibung**                                   |
|----------------------------|---------------------------------------------------|
| `Main.java`                 | Startpunkt der Anwendung mit interaktivem Menü   |
| `LoginService.java`         | Verantwortlich für die Authentifizierung         |
| `Ingredient.java`           | Klasse für Zutaten mit Nährwerten                |
| `Recipe.java`               | Klasse für Rezepte mit einer Zutatenliste        |
| `pom.xml`                   | Maven-Konfigurationsdatei für Abhängigkeiten     |

---

## **3. Installation & Setup**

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

## **4. Funktionen der Konsole**

Nach dem Start der Anwendung wird ein interaktives Menü angezeigt:

```
1 - Alle Rezepte anzeigen
2 - Zutaten anzeigen
3 - Benutzer einsehen
4 - Rezeptfilter benutzen
5 - Beliebteste Rezepte
6 - Beenden
```

### **Rezepte abrufen**
- `getRecipes()`: Ruft alle Rezepte von der API ab und zeigt sie in der Konsole an.

### **Zutaten abrufen**
- `getIngredients()`: Holt eine Liste aller Zutaten von der API und gibt diese aus.

### **Benutzer anzeigen**
- `viewUser()`: Zeigt Benutzerinformationen wie ID, Name und Rezepte über eine GraphQL-Abfrage an.

### **Rezeptfilter nutzen**
- `filterRecipes()`: Nutzer kann nach Kalorien, Fett, Kohlenhydraten, Zucker, Eiweiß und Salz filtern.

### **Beliebteste Rezepte abrufen**
- `filterMostFavoriteRecipes()`: Holt die beliebtesten Rezepte basierend auf Favoriten.

---

## **5. Architektur & API-Anbindung**

### **Modell-Klassen**

#### **Ingredient.java - Zutatenmodell**
```java
public class Ingredient {
    private Long id;
    private String name;
    private double kcal, fett, kohlenhydrate, zucker, eiweiss, salz;
}
```

#### **Recipe.java - Rezeptmodell**
```java
public class Recipe {
    private Long id;
    private String name;
    private String description;
    private double kcal, fett, kohlenhydrate, zucker, eiweiss, salz;
    private List<Ingredient> ingredients;
}
```

### **REST-API Kommunikation**
Die Anwendung nutzt **Apache HttpClient**, um mit einer REST-API zu kommunizieren. Mit graphQl wird über den Pfad /api/restgraphql. Es wäre auch möglich graphql Anfragen über /api/graphql zu versenden, jedoch für restgraphql von unserem Team programmiert und sollte daher genutzt werden. :

| **HTTP-Methode** | **Endpunkt**                     | **Beschreibung** |
|------------------|---------------------------------|------------------|
| **POST**        | `/api/users/login`              | Benutzer-Login  |
| **GET**         | `/api/recipes`                  | Alle Rezepte abrufen |
| **GET**         | `/api/ingredients`              | Alle Zutaten abrufen |
| **POST**        | `/api/restgraphql`              | Benutzer & Rezeptfilter (GraphQL) |

```

---

## **6. Abhängigkeiten & Build-Prozess**

### **Verwendete Bibliotheken**

1. Apache HttpClient

Version: 4.5.13Grund: Diese Bibliothek wird für die HTTP-Kommunikation mit externen APIs genutzt. Sie ermöglicht das Senden von GET, POST, PUT und DELETE-Anfragen an das Backend. Damit kann die Anwendung REST- und GraphQL-Anfragen stellen und Daten von der API empfangen.

2. Gson

Version: 2.10.1Grund: Gson wird für die Serialisierung und Deserialisierung von JSON-Daten verwendet. Es konvertiert Java-Objekte in JSON-Format und umgekehrt, sodass die erhaltenen API-Daten leicht verarbeitet und genutzt werden können.
```

### **Build-Prozess**
```sh
mvn clean install
```

### **JAR-Datei erstellen**
```sh
mvn package
```

### **JAR-Datei ausführen**
```sh
java -jar target/console-1.0-SNAPSHOT.jar
```

---

## **7. Fehlerbehandlung**

## **Fehlerbehandlung in der Angular HTTP SPA**

### **1. Robuste Benutzerführung**
Die Anwendung stellt sicher, dass der Benutzer **keine ungültigen Eingaben** machen kann. Alle Eingaben, die die Geschäftslogik ausführen können, sind durch eine **strukturierte Benutzerführung** dem Anwender jederzeit sichtbar. Falsche Eingaben können gemacht werden, bringen den Benutzer aber nur immer wieder zurück zum Menü und lassen das Programm nicht abbrechen.

- Der Benutzer kann nur aus den vorgegebenen Menüoptionen wählen, um Requests an das Backend auszuführen.
- Falls eine ungültige Auswahl getroffen wird, kann der Benutzer eine neue Eingabe tätigen, **ohne dass das Programm abstürzt**.

### **2. Validierung von Benutzerinteraktionen**
- Nur registrierte Benutzer können Daten anzeigen lassen
- Der Login-Prozess erlaubt nur korrekt formatierte Benutzernamen und Passwörter.

### **3. Backend-Fehlersicherheit**
Die Anwendung basiert auf einer **fehlerfreien Kommunikation mit dem Backend**.  
Falls das Backend keine Fehler enthält, wird auch die Konsole **keine Abstürze oder unvorhergesehenen Probleme** verursachen.  

### **4. Fazit**
Dank der robusten Fehlerbehandlung kann der Benutzer **nur gültige Eingaben machen** und wird gezielt durch das Programm geführt. Falls das Backend fehlerfrei ist, läuft die Konsole ebenfalls **ohne Abstürze oder ungewollte Unterbrechungen**. Dies stellt eine **hohe Stabilität und Benutzerfreundlichkeit** sicher.


---

## **8. Fazit**

Diese Java-Konsolenanwendung bietet eine einfache Möglichkeit, Rezepte und Zutaten schnell und ressourcenschonend anzuzeigen. 
Durch den Einsatz eines erweiterbaren Interaktiven Menü und das Einsetzen des HTTP-Clients kann das Programm noch beliebig erweitert werden.

