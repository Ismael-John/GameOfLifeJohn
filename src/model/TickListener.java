package model;

public interface TickListener { // Contract Observer pattern
    void onTick(int tickNumber); // Elke klasse die moet weten wanneer ticks gemaakt worden, implement dit,
    // controller gebruikt methode om elke tick de game te updaten //
}
