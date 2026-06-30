package controller;

import model.CellType;
import model.GameBoard;
import model.GameClock;
import model.TickListener;
import view.ControlPanel;
import view.GameView;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameController implements TickListener { // implenteerd de onTick methode, controller luitsterd naar gameclock,
    // als de klok tikt dan krijgt de controller een update
    private final GameBoard board;
    private final GameView view;
    private final GameClock clock; // met welke bord, scherm of klok hij werkt
    private CellType selectedType = CellType.CONWAY; // begint standaard op conway in het dropdown menu

    public GameController (GameBoard board, GameView view, GameClock clock) { // koppelt alles bij het beginnen van de game
        this.board = board; // sla binnengekomen logica op in de klasse zelf (this.)
        this.view = view;
        this.clock = clock;

        this.clock.addSubscriber (this); // regristeren controller bij klok (dus naar ticks luisteren)
        initControlActions (); // alle controlpanel knoppen koppelen aan functies

        this.view.addGridMouseListener(new MouseAdapter () { // luisteren naar alle muisklikken
            @Override // doet precies: overschrijven van standaard lege muisklik methode java, onderstaande code gebruiken ipv
            public void mousePressed (MouseEvent e) { // bereken op elke vak coordinaat waar er geklikt wordt
                int cellX = e.getX () / view.getCellSize ();
                int cellY = e.getY () / view.getCellSize ();

                if (SwingUtilities.isRightMouseButton (e) || e.isControlDown ()) { // rechter muisknop of ctrl zet NONE
                    board.setCell (cellX, cellY, CellType.NONE);
                } else { // anders plaatst de cel het geselecteerde type cel
                    board.setCell (cellX, cellY, selectedType);
                }
                view.updateView (clock.getTickNumber ()); // vraagt huigige tick aan en ververst scherm
            }
        });
        view.updateView (clock.getTickNumber ()); // vraagt huigige tick aan en ververst scherm
    }

    private void initControlActions () { // koppelen van knoppen aan functies
        ControlPanel c = view.getControlPanel ();
        c.setStartAction (e -> clock.start ()); // starten van de tijd
        c.setPauseAction (e -> clock.pause()); // stoppen van de tijd
        c.setResetAction (e -> {
            clock.reset(); // zet de klok op 0
            board.clear(); // bord legen
            view.updateView (clock.getTickNumber()); // scherm verversen
        });
        c.setFasterAction (e -> clock.speedUp()); // sneller maken
        c.setSlowerAction (e -> clock.slowDown()); // slomer maken
        c.getTypeChooser ().addActionListener (e -> { // kiezen van celtype in het dropdown menu
            if (c.getTypeChooser ().getSelectedIndex () == 0) {
                selectedType = CellType.CONWAY;
            } else {
                selectedType = CellType.ALTERNATIVE;
            }
        });
    }

    @Override // vult de verplichte onTick-methode van de TickListener in, elke tick voert Java deze code methode uit
    public void onTick (int tickNumber) {
        board.calculateNextGenerate (); // bereken de cellen van de volgende tick
        view.updateView (tickNumber); // teken het scherm van de nieuwe tick
    }
}
