package model;

public class GameBoard {
    private final int size; // de grootte van het bord, dat niet tijdens de game kan worden aangepast
    private CellType [][] grid; // het 2d bord waar cellen leven

    public GameBoard (int size) {
        this.size = size; // snap ik niet
        this.grid = new CellType [size][size]; // snap ik totaal niet
        clear (); // verwijder standaard alles en houd alleen nog lege NONE waardes in het bord
    }

    public void clear () { // loop alle X en Y posities van het bord door en verander in NONE (maak leeg)
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                grid [x][y] = CellType.NONE;
            }
        }
    }

    public CellType getCell (int x, int y) { // controlleren of de positie van een cell binnen de grid valt
        if (x >= 0 && x < size && y >= 0 && y < size) {
            return grid [x][y];
        }
        return CellType.NONE; // geef leeg vak terug (die buiten het bord vallen in dit geval)
    }

    public void setCell (int x, int y, CellType type) { // wijzig de cel(type) als de positie binnen het bord valt
        if (x >= 0 && x < size && y >= 0 && y < size) {
            grid [x][y] = type;
        }
    }

    public int countNeighbors (int cellX, int cellY, CellType type) { // doorlopen alle omliggende vakken rondom een cell
        int count = 0; // teller begint op 0 om aantal buren bij te houden
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue; // sla het middelste vak over, een cel is niet zijn eigen neighbor
                int checkX = cellX + i; // bereken de coordinaten van het buurvak dat gechecked wordt
                int checkY = cellY + j;

                if (checkX >= 0 && checkX < size && checkY >= 0 && checkY < size) { // check of buren niet buiten het bord vallen
                    if (type == CellType.NONE) {
                        if (grid [checkX][checkY] != CellType.NONE) { //checken elke cel als die niet gelijk zijn aan NONE
                            count++; // tellen elke levende buur als dat niet gelijk zijn aan NONE zo is.
                        }
                    } else {
                        if (grid [checkX][checkY] == type) {
                            count++; // specifiek tellen van buren gevraagde type
                        }
                    }
                }
            }
        }
        return count; // geef aantal buurcellen terug
    }

    public void calculateNextGenerate () { // tijdelijk leeg bord aanmaken, zodat huidige bord niet wordt aangepast bij tellen
        CellType [][] nextGrid = new CellType [size][size];

        for (int x = 0; x < size; x++) { // doorloop elk vak van het bord
            for (int y = 0; y < size; y++) {
                CellType current = grid [x][y];
                int totalNeighbors = countNeighbors(x,y, CellType.NONE); // per vak, tel aantal type buren
                int conwayNeighbors = countNeighbors(x, y, CellType.CONWAY);
                int alternativeNeighbors = countNeighbors(x, y, CellType.ALTERNATIVE);

                if (current == CellType.CONWAY) {
                    if (totalNeighbors == 2 || totalNeighbors == 3) { // conway cell overleeft alleen met dit aantal buren
                        nextGrid [x][y] = CellType.CONWAY; // if dit, dan blijft conway leven
                    } else {
                        nextGrid [x][y] = CellType.NONE; // anders verandert de cell in een NONE
                    }
                } else if (current == CellType.ALTERNATIVE) { // alt cell overleeft tussen dit aantal neighbors
                    if (totalNeighbors >= 2 && totalNeighbors <= 4) {
                        nextGrid [x][y] = CellType.ALTERNATIVE; // if dit, dan blijft alt leven
                    } else {
                        nextGrid [x][y] = CellType.NONE; // anders verandert de cell in NONE
                    }
                } else { // cell kan op dit vak geboren worden, bepaalt aantal wanneer een cel geboren wordt
                    boolean conwayMake = (conwayNeighbors == 3);
                    boolean altMake = (alternativeNeighbors == 4);

                    if (conwayMake && altMake) { // als beide types op dit bord willen geboren worden, maak dan altijd conway aan
                        nextGrid [x][y] = CellType.CONWAY;
                    } else if (conwayMake) { // conway wordt aangemaakt
                        nextGrid [x][y] = CellType.CONWAY;
                    } else if (altMake) { // alt wordt aangemaakt
                        nextGrid [x][y] = CellType.ALTERNATIVE;
                    } else {
                        nextGrid [x][y] = CellType.NONE; // vak blijft leeg
                    }
                }
            }
        }
        grid = nextGrid; // vervangen van oude bord, voor het nieuw berekende bord
    }

    public int getCellCount (CellType type) { // tellen en doorlopen van het totaal levende cellen (alt of con)
        int count = 0;
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (grid [x][y] == type) count++;
            }
        }
        return count; // aantal van die levende cellen terug geven
    }

    public int getSize () { // getter geeft grootte bord door (aan andere klassen)
        return size;
    }
}
