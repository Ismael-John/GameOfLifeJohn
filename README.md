# Game of Life (Java Swing)

Een modulaire Java-implementatie van John Conway's bekende cellular automaton *Game of Life*, opgebouwd met het Model-View-Controller (MVC) architectuurpatroon.

![Java Version](https://img.shields.io/badge/Java-17%2B-blue.svg)
![Architecture](https://img.shields.io/badge/Architecture-MVC-green.svg)

---

## Functionaliteiten

* **Interactief grid:** Plaats of verwijder cellen op het bord met de muis.
* **Meerdere celtypes:** Schakel via het dropdown-menu tussen standaard Conway-cellen en alternatieve regels.
* **Tijdsbediening:** Start, pauzeer, versnel of vertraag de simulatie.
* **Reset-optie:** Zet het bord en de klok direct terug naar de begintoestand.
* **Flexibele bediening:** Ondersteunt zowel de rechtermuisknop als `Ctrl + Klik` om cellen te wissen.

---

## Direct Uitvoeren (Shortcut)

Het project bevat een kant-en-klare shortcut/runnable script waarmee de applicatie direct gestart kan worden zonder handmatig te compileren:

* **Windows:** Dubbelklik op de shortcut of het bestand `run.bat` in de root-map.
* **macOS / Linux:** Voer het runnable script `run.sh` uit in de terminal:
  ```bash
  ./run.sh
Architectuur & Ontwerp
De applicatie is ontworpen met een sterke focus op de principes van Object-Oriented Programming (OOP) en schone code-architectuur.

1. Model-View-Controller (MVC)
Model (model package): Beheert de speldata, de burentelling en het verloop van de simulatie (GameBoard, GameClock, CellType). Het model heeft geen kennis van de visuele weergave.

View (view package): Verantwoordelijk voor het renderen van het grid en het bedieningspaneel op het scherm (GameView, ControlPanel).

Controller (controller package): Vangt gebruikersinvoer (muisklikken en knoppen) op en stuurt op basis daarvan het Model en de View aan (GameController).

2. Design Patterns
Observer Pattern: Geïmplementeerd via de TickListener interface en de GameClock. De GameController abonneert zich op de klok en reageert automatisch zodra er een 'tick' plaatsvindt, zonder dat de klok strak gekoppeld is aan de controller.

3. Software Principles
Single Responsibility Principle (SRP): Elke klasse vervult één duidelijke rol binnen het systeem (bijvoorbeeld: GameClock regelt alleen de tijd, GameView alleen de visualisatie).

Encapsulation: Alle instantievariabelen zijn private afgeschermd en alleen toegankelijk via gecontroleerde public methoden (getters/setters).

Type-Safety: Gebruik van de enum CellType voorkomt ongeldige toestanden in het raster.

Projectstructuur
Plaintext
src/
├── controller/
│   └── GameController.java       # Verbindt de View, het Model en de Klok
├── model/
│   ├── CellType.java             # Enum met de mogelijke celtoestanden
│   ├── GameBoard.java            # Datalogica, grid-beheer en burentelling
│   ├── GameClock.java            # Timer-logica en Publisher voor ticks
│   └── TickListener.java         # Interface voor het Observer Pattern
├── view/
│   ├── ControlPanel.java         # UI-paneel met de bedieningsknoppen
│   └── GameView.java             # Visualisatie van het speelbord
└── Main.java                     # Applicatie-entrypoint (Dependency Injection)
Handmatig Compileren & Uitvoeren
Mocht je de broncode handmatig willen compileren via de terminal:

Vereisten
JDK: Java Development Kit 17 of hoger.

Stappen
Kloon de repository:

Bash
git clone [https://github.com/ismael-john/gameoflifejohn.git](https://github.com/ismael-john/gameoflifejohn.git)
cd game-of-life
Compileer de broncode:

Bash
javac -d bin src/**/*.java src/*.java
Start de applicatie:

Bash
java -cp bin Main
