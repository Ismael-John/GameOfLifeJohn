import controller.GameController;
import model.GameBoard;
import model.GameClock;
import view.GameView;

import javax.swing.*;

public class Main {
    public static void main (String[] args) {
        SwingUtilities.invokeLater (() -> {
            GameBoard modelBoard = new GameBoard (1000); // maak bord aan met grootte
            GameClock modelClock = new GameClock (); // maak klok aan
            GameView view = new GameView (modelBoard); // maak scherm aan

            new GameController (modelBoard, view, modelClock); //maak controller aan en geef hem alles mee, zodat controller alles bestuurt
        });
    }
}