package model;

import javax.swing.Timer;
import java.util.ArrayList;
import java.util.List;

public class GameClock {
    private int tickNumber = 0; // aantal ticks bijhouden, start bij 0
    private int delay = 500; // wacht delay in miliseconden tussen ticks
    private final List<TickListener> listeners = new ArrayList<> (); // lijst met alle observers
    private final Timer timer; // telt elke 500 ms af en voert elke tick code uit

    public GameClock () {
        timer = new Timer (delay, e -> {
            tickNumber++; // verhoogt de tick elke keer met 1
            notifySubscribers (); // roept ontick aan voor alle observers
        });
    }

    public void addSubscriber (TickListener listener) {
        listeners.add (listener); // voegt luisteraar toe aan de lijst, zodat deze updates gaat ontvangen
    }

    public void start () { // starten van de timer
        timer.start ();
    }

    public void pause () { // zet de timer op pauze
        timer.stop ();
    }

    public void reset () { // stoppen van timer, ticks beginnen weer vanaf 0
        timer.stop ();
        tickNumber = 0;
    }

    public void speedUp () { // verlaagt -= -> haal delays weg (100 ms delay) -> spel gaat sneller, minder delays
        if (delay > 100) {
            delay -= 100;
            timer.setDelay (delay);
        }
    }

    public void slowDown () { // verhoogt += -> voeg delays toe (100 ms delay) -> spel gaat langzamer, dmv meer delay
        delay += 100;
        timer.setDelay (delay);
    }

    private void notifySubscribers () { // loop door alle observers en geef hun het huidige tick aantal door
        for (TickListener listener : listeners) {
            listener.onTick (tickNumber); //? betekent dit laten luisteren?
        }
    }

    public int getTickNumber () { // geef de huidige tick stand terug
        return tickNumber;
    }
}
