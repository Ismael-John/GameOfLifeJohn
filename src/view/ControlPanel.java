package view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class ControlPanel extends JPanel { // controlpanel overerft van java panel, zodat er een grafisch scherm verschijnt.
    private final JButton startBtn = new JButton("Start");
    private final JButton pauseBtn = new JButton("Pause");
    private final JButton resetBtn = new JButton("Reset");
    private final JButton fasterBtn = new JButton("Faster");
    private final JButton slowerBtn = new JButton("Slower"); // knoppen aanmaken voor de functies
    private final JComboBox<String> typeChooser = new JComboBox<> (new String[]{"Conway Cell (Groen)", "Alternatieve Cell (Blauw)"}); // combobox, dus een dropdown menu aan maken om te kiezen tussen con en alt cells

    public ControlPanel () { // voeg aan de balk alle knoppen toe in deze volgorde
        add (startBtn);
        add (pauseBtn);
        add (resetBtn);
        add (fasterBtn);
        add (slowerBtn);
        add (new JLabel ("Plaats type: "));
        add (typeChooser);
    }
    // jcombo public maken zodat de controller de cell selectie kan lezen
    public JComboBox<String> getTypeChooser () { return typeChooser; }

    // methode die koppelen klik acties vanuit gamecontroller aan de controlpanel knoppen
    public void setStartAction (ActionListener a) { startBtn.addActionListener(a); }
    public void setPauseAction (ActionListener a) { pauseBtn.addActionListener(a); }
    public void setResetAction (ActionListener a) { resetBtn.addActionListener(a); }
    public void setFasterAction (ActionListener a) { fasterBtn.addActionListener(a); }
    public void setSlowerAction (ActionListener a) { slowerBtn.addActionListener(a); }
}