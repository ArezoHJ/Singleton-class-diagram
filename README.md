# Singleton – klassdiagram

Det här projektet visar hur designmönstret **Singleton** kan implementeras i Java. Mönstret ser till att en klass bara har en instans och ger en gemensam metod för att hämta den.

## Vad programmet visar

- `SingleObject` har en privat konstruktor, så andra klasser kan inte skapa egna instanser direkt.
- Den enda instansen skapas i den statiska variabeln `instance`.
- Metoden `getInstance()` returnerar alltid samma instans.
- `SingletonPatternDemo` hämtar instansen två gånger, anropar `showMessage()` och jämför referenserna. Utskriften `Samma instans: true` visar att båda variablerna pekar på samma objekt.

## Klassdiagram

```mermaid
classDiagram
    class SingleObject {
        - SingleObject()
        - SingleObject instance$
        + getInstance() SingleObject$
        + showMessage() void
    }

    class SingletonPatternDemo {
        + main(String[] args) void
    }

    SingletonPatternDemo ..> SingleObject : hämtar instansen
```

## Projektstruktur

```text
src/
├── SingleObject.java
└── SingletonPatternDemo.java
```

## Köra programmet

Du behöver ha Java JDK installerat. Kör följande kommandon från projektets rotmapp:

```bash
javac -d out src/*.java
java -cp out SingletonPatternDemo
```

Exempel på utskrift:

```text
Hello from Singleton
Hello from Singleton
Samma instans: true
```

## Filer

- `SingleObject.java` innehåller Singleton-klassen.
- `SingletonPatternDemo.java` innehåller programmets `main`-metod och demonstrerar mönstret.
