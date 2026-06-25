# Zeugnisanwendung
> Ein Konsolenprogramm, das ein Schulzeugnis für eine Person erstellt, Gegenstände mit Noten verwaltet und diese alphabetisch sortiert ausgibt.

---

## 📋 Projektinformationen

| Feld              | Inhalt                          |
|-------------------|---------------------------------|
| **Projektname**   | Zeugnisanwendung                |
| **Klasse / Kurs** | 1a APC                          |
| **Schuljahr**     | 2026                            |
| **Abgabedatum**   | 24.06.2026                      |
| **Autor/in**      | Betül Celik                     |
| **Lehrer/in**     | Gerhard Jarz                    |
| **Fach**          | Programmieren / Java            |

---

## 📝 Projektbeschreibung

- **Ziel der Anwendung:** Das Programm erstellt ein Schulzeugnis für eine Person. Personendaten und Gegenstände mit Noten werden eingelesen, alphabetisch sortiert und als Zeugnis ausgegeben.
- **Hauptfunktionen:**
  - Personendaten (Vorname, Nachname, Geburtsdatum, Zeugnisdatum) einlesen.
  - Gegenstände mit Bezeichnung, Kurzbezeichnung und Note hinzufügen (max. 10).
  - Gegenstände alphabetisch sortieren (Bubble Sort mit `Collections.swap()`).
  - Zeugnis formatiert in der Konsole ausgeben.

---

## 📋 Wichtige Funktionen der Zeugnis-Klasse

| Funktion | Beschreibung |
|----------|--------------|
| `addSubject(Gegenstand g)` | Fügt einen neuen Gegenstand zur Liste hinzu (max. 10). |
| `sortSubjects()` | Sortiert die Gegenstände alphabetisch (Bubble Sort mit `Collections.swap()`). |
| `printCertificate()` | Gibt das vollständige Zeugnis formatiert in der Konsole aus. |

---

## 📸 Bildschirmfoto

> Füge hier eine Bildschirmaufnahme des laufenden Programms ein.

![Bildschirmfoto des Programms](./bildschirmfoto.png)

<!-- So fügst du ein Bildschirmfoto ein:
     1. Aufnahme erstellen und als "bildschirmfoto.png" im Projektordner speichern
     2. Den Pfad oben anpassen, falls das Bild woanders liegt -->

---

## 🛠️ Entwicklungsumgebung

### Verwendete Programme & Werkzeuge

| Programm / Werkzeug  | Version         | Zweck                         |
|----------------------|-----------------|-------------------------------|
| IntelliJ IDEA        | Neueste Version | Entwicklungsumgebung          |
| Java Development Kit | 17 / 21         | Kompilieren und Ausführen     |
| Strukto.io           | Web-Version     | Erstellung des Struktogramms  |

### Zusatzpakete & Bibliotheken

| Paket / Bibliothek      | Version  | Zweck                                              |
|-------------------------|----------|----------------------------------------------------|
| java.util.Scanner       | Standard | Einlesen von Benutzereingaben über die Konsole     |
| java.util.ArrayList     | Standard | Dynamische Liste zur Speicherung der Gegenstände   |
| java.util.Collections   | Standard | `Collections.swap()` für den Bubble Sort           |

### Betriebssystem (Entwicklung)

- **Betriebssystem:** Windows

---

## 🚀 Installation & Ausführung

### Voraussetzungen

- [x] Java ist installiert
- [x] Entwicklungsumgebung (IntelliJ) oder Kommandozeile ist vorhanden

### Schritte

```text
# 1. In den Projektordner wechseln
cd [Pfad-zum-Ordner]

# 2. Quellcode kompilieren (alle drei Dateien)
javac Gegenstand.java Zeugnis.java Main.java

# 3. Programm starten
java Main
```

> **Hinweis:** Das Datum bitte im Format TT.MM.JJJJ eingeben (z. B. 01.09.2008).

---

## 🔗 Quellen

### Verweise & Dokumentation

| Quelle                      | Beschreibung                                        |
|-----------------------------|-----------------------------------------------------|
| Unterrichtsmaterial         | Unterlagen: OOP, Klassen, ArrayList, Algorithmen    |
| Java Collections Dokumentation | Offizielle Beschreibung der Collections-Klasse   |

### KI-Unterstützung

| Werkzeug           | Verwendete Anfrage / Zweck                                                                          |
|--------------------|-----------------------------------------------------------------------------------------------------|
| Claude (Anthropic) | „Hilfe bei der Erstellung einer Zeugnisanwendung mit Gegenstand-Klasse, ArrayList und Bubble Sort." |

---

## ⚠️ Bekannte Probleme / Einschränkungen

- [x] Das Programm hat keine grafische Oberfläche, sondern läuft nur in der Text-Konsole.
- [x] Es kann nur ein Zeugnis pro Programmstart erstellt werden.
- [x] Maximal 10 Gegenstände können hinzugefügt werden.

---

## 📄 Lizenz

Dieses Projekt wurde im Rahmen des Schulunterrichts erstellt und ist nicht für die kommerzielle Nutzung vorgesehen.
