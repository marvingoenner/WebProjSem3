# **GraphQL API Dokumentation**

## **1. Einleitung**  
Die **GraphQL API** ermöglicht flexible und dynamische Abfragen für **Rezepte**, **Zutaten** und **Benutzerdaten**.  
Anstatt einfache CRUD-Anfragen zu duplizieren, fokussiert sich GraphQL auf **kombinierte und spezialisierte Abfragen**, die Daten aus verschiedenen Services (RecipeService, UserService) zusammenführen. Somit stellt GraphQL keine eigenen Daten sondern fragt diese bei den einzelnen Microservices an und nutzt diese über die DTO-Klassen.



## **2. Schnittstellen**

Die GraphQL API interagiert mit mehreren Schnittstellen, um Daten aus verschiedenen Microservices zu kombinieren:

| **Schnittstelle**            | **Beschreibung**                                   | **Rolle für GraphQL**                                  |
|------------------------------|---------------------------------------------------|-----------------------------------------------------|
| **API Gateway**              | Schnittstelle zwischen Client und Microservices   | Leitet GraphQL-Anfragen weiter, übernimmt Authentifizierung |
| **RecipeService (REST)**     | Verwalten von Rezepten und Zutaten                | Bietet CRUD-Operationen und stellt Daten für GraphQL bereit |
| **UserService (REST)**       | Benutzerverwaltung und Authentifizierung          | Bietet CRUD-Operationen und stellt Daten für GraphQL bereit |

## Architektur / Abfragelogik GraphQL

![API Gateway Architektur](diagrams/graphqldiagram.png)  

## **3. Schemadefinition für GraphQL**

### **Dynamische und kombinierte Abfragen (User und Rezepte)**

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

## **4. Funktionsbeschreibung**

GraphQL ist konkret für die Suche und Filterung verantwortlich. Dynamische Abfragen über die REST-Services zu realisieren wäre sehr aufwendig und komplex, die Funktionsweise für GraphQL ist ideal für komplexe oder auch gezielte Abfragen bei einer hohen Anzahl an möglichen Abfragen. Außerdem sollen die Rezepte- und Benutzerdaten durch GraphQL kombiniert werden. Grundsätzlich sind die REST-Services unabhängig voneinander, jedoch speichert das User-Objekt eine Liste mit Rezeptfavoriten. Hier die gesamten Rezeptobjekte zu speichern wäre ebenfalls ineffizient, daher bietet es sich an diese Daten im Nachhinein mit GraphQL zu verknüpfen. Die REST-Services übernehmen  die Verwaltung der Daten und stellen auch die Daten zur Verfügung. Alle Operationen zur Erstellung, Änderung oder Löschung von Rezept- oder Benutzerdaten wird direkt über die REST-Services vorgenommen, dass ist auch der Grund warum GraphQL keine Mutations zur Verfügung stellt. GraphQL bietet  alle Funktionen an, welche entweder zu dynamisch oder komplex sind für die REST-Services selbst, oder Funktionen welche Daten aus beiden REST-Services benötigen. In der folgenden Übersicht werden diese Funktionalitäten voneinander abgegrenzt:

| **Kategorie**            | **Beschreibung**                                                                                     | **Queries**                                                        |
|--------------------------|-----------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------|
| **Rezeptabfragen**  | Informationen, die nur aus dem RecipeService stammen (z.B. Rezeptliste, Filterung nach Nährwerten)   | allRecipes, getRecipe, searchRecipes   |
| **Userabfragen**       | Informationen die nur aus dem UserService stammen (z.B. Userliste, Favoritenliste vom User)                   | allUsers, getUserById, searchRecipeIDsByUser                     |
| **Kombinierte Abfragen**     | Informationen aus Rezept- und Benutzerservice kombiniert                                            | searchRecipesByUser, getUsersWithRecipesAndIngredients, getUsersWithSimilarRecipes, getMostFavoriteRecipes   |

---
## **5. Fehlerbehandlung in GraphQL**  

GraphQL gibt Fehler nicht über HTTP-Statuscodes zurück, sondern als Teil der API-Antwort. Wenn eine Anfrage fehlschlägt, erscheint das `errors`-Feld in der Response, während der HTTP-Status oft `200 OK` bleibt.  

### **Arten von Fehlern in GraphQL**  
- **Validierungsfehler:** Falsche Query-Syntax oder ungültige Variablen (z. B. falscher Datentyp)  
- **Berechtigungsfehler:** Der Benutzer hat keine Rechte, um die angeforderte Ressource zu sehen
- **Datenbankfehler:** Die angeforderte Ressource existiert nicht oder kann nicht geladen werden 

GraphQL-Clients wie **Apollo für Angular** können diese Fehler automatisch erkennen und auswerten. Sie unterscheiden zwischen **GraphQL-spezifischen Fehlern**, die in der API-Antwort enthalten sind, und **Netzwerkfehlern**, die durch Verbindungsprobleme oder fehlende Serverantworten entstehen. Dadurch können Clients entsprechend auf Fehler reagieren, beispielsweise Fehlermeldungen anzeigen oder alternative Datenquellen verwenden.

## **6. Beispiel-Queries**

**Beispiel-Query: Öffentliche und Favoritenrezepte eines Benutzers**  

Query 1:
query MyQuery {
  searchRecipes(descriptionContains: "egg", maxFett: 130) {
    fett
    id
  }
}

Antwort 1:
{
  "data": {
    "searchRecipes": [
      {
        "fett": 126,
        "id": "3"
      },
      {
        "fett": 125.7,
        "id": "6"
      }
    ]
  }
}

Query 2:
query MyQuery {
  getMostFavoriteRecipes(amount: 1) {
    description
    eiweiss
    kcal
  }
}

Antwort 2:
{
  "data": {
    "getMostFavoriteRecipes": [
      {
        "description": "A classic pancake recipe, perfect for Breakfast.",
        "eiweiss": 27.4,
        "kcal": 1665
      }
    ]
  }
}

## **7. Fazit**  

Die GraphQL API ermöglicht flexible und dynamische Abfragen, die Daten aus mehreren Microservices kombinieren. Durch gezielte Queries können Clients nur die benötigten Daten abrufen, wodurch unnötige API-Aufrufe vermieden werden.  

Die Implementierung von GraphQL verbessert die Effizienz komplexer Datenabfragen und vereinfacht die Datenaggregation aus verschiedenen Services. Während CRUD-Operationen weiterhin über die REST-APIs der Microservices erfolgen, übernimmt GraphQL die Optimierung von Such- und Filterfunktionen.  

Die Integration mit modernen Frontend-Technologien wie Apollo in Angular sorgt für eine effiziente Nutzung und Fehlerbehandlung. GraphQL bietet somit eine leistungsfähige Alternative zu traditionellen REST-Schnittstellen und schafft eine flexible Grundlage für eine skalierbare API-Architektur.
