package view;

import model.CellType;
import model.GameBoard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;

public class GameView extends JFrame { // // gameview overerft van java panel, zodat er een grafisch scherm verschijnt
    private final int cellSize = 20; // grootte van cell in pixels (dus 20x20 pixels)
    private final GameBoard board; // board uit model importeren
    private final JPanel gridPanel; // paneel waar veld getekent wordt
    private final JLabel statusLabel = new JLabel ("Ticks : 0 | Conway Cells: 0 | Alternatieve Cells : 0"); // tekstbalk aanmaken
    private final ControlPanel controlPanel = new ControlPanel (); // knoppen bovenin

    public GameView (GameBoard board) { // meegeven van gameboard uit model, zodat view weet wat getekent moet worden
        this.board = board;
        setTitle ("Conway's Game Of Life (John Edition)");
        setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
        setLayout (new BorderLayout ()); // verdelen van het scherm in vakken

        gridPanel = new JPanel () { // tekenvlak maken
            public void paintComponent (Graphics g ) {
                super.paintComponent (g); // scherm eerst leeg maken
                drawGrid (g); // methode gebruiken om cellen te tekenen
            }
        };

        int panelSize = board.getSize () * cellSize; // berekenen totale grootte van het bord (in pixels)
        gridPanel.setPreferredSize (new Dimension (panelSize, panelSize)); // instellen van de berekende grootte
        gridPanel.setBackground(Color.GRAY);

        JScrollPane scrollPane = new JScrollPane (gridPanel); // scrollbaar maken van bord
        add (scrollPane, BorderLayout.CENTER); // bord in het midden van het scherm
        add (controlPanel, BorderLayout.NORTH); // knoppen en dropdown menu bovenin
        add (statusLabel, BorderLayout.SOUTH); // status bar onderin

        setSize (800, 600); // grootte van het venster
        setLocationRelativeTo (null); // netjes opstarten in het midden van het beeldscherm
        setVisible (true);

        SwingUtilities.invokeLater (() -> { // berekenen van het middenpunt van het bord
            int centerX = panelSize / 2 - (scrollPane.getViewport ().getWidth () / 2);
            int centerY = panelSize / 2 - (scrollPane.getViewport ()).getHeight () / 2;
            scrollPane.getHorizontalScrollBar ().setValue (centerX); // scrollbalken staan automatisch in het midden
            scrollPane.getVerticalScrollBar ().setValue (centerY);
        });
    }

    private void drawGrid (Graphics g) { // alle vakken doorlopen en een kleur geven op basis van celltype
        int size = board.getSize ();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                CellType type = board.getCell(x, y);
                if (type == CellType.CONWAY) {
                    g.setColor (Color.GREEN);
                    g.fillRect(x * cellSize, y * cellSize, cellSize - 1, cellSize - 1);
                } else if (type == CellType.ALTERNATIVE) {
                    g.setColor (Color.CYAN);
                    g.fillRect (x * cellSize, y * cellSize, cellSize - 1, cellSize -1);
                }
            }
        }

        g.setColor (Color.LIGHT_GRAY);
        for (int x = 0; x < size; x++) {
            g.drawLine (x * cellSize, 0 , x * cellSize, size * cellSize);
        }
        for (int y = 0; y <= size; y++) {
            g.drawLine (0, y * cellSize, size * cellSize, y * cellSize);
        }
    }

    public void updateView (int ticks) { // haal statistieken op en ververs scherm
        int conwayCount = board.getCellCount (CellType.CONWAY); // aantal conway
        int altCount = board.getCellCount (CellType.ALTERNATIVE); // aantal alt
        statusLabel.setText ("Ticks: " + ticks + " | Conway Cells: " + conwayCount + " | Alternatieve Cells: " + altCount);
        gridPanel.repaint (); // opnieuw paintcomponent uit te voeren om scherm weer opnieuw te tekenen
    }

    public int getCellSize () { return cellSize; } // getten hoe groot een cell grootte is (in pixels)
    public ControlPanel getControlPanel () { return controlPanel; } // knoppenbalk opvragen
    public void addGridMouseListener (MouseAdapter adapter) { gridPanel.addMouseListener (adapter); } // luisteren, speler klikt en plaatst
}
