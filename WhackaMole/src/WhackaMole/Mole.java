package WhackaMole;

import javax.swing.*;
import java.awt.*;

public class Mole extends JButton {

    // Members
    private boolean hasMole;
    private int row;
    private int column;

    static imageLoader loader = new imageLoader();

    // Constructor
    Mole(int row, int column) {

        this.row = row;
        this.column = column;

        hasMole = false;

        setPreferredSize(new Dimension(100,100));
        setContentAreaFilled(true);
        setOpaque(true);
        setFocusPainted(false);

        setBackground(Color.decode("#e3f1d0"));
    }

    // Show Mole
    public void showMole() {

        hasMole = true;
        setIcon(loader.getRandomMole());
    }

    // Hide Mole
    public void hideMole() {

        hasMole = false;
        setIcon(null);
    }

    // Check Mole
    public boolean isMole() {

        return hasMole;
    }

    // Set Mole
    public void setMole(boolean value) {

        hasMole = value;
    }

    // Reset Button
    public void resetButton() {

        hasMole = false;

        setIcon(null);

        setEnabled(true);

        setBackground(Color.decode("#e3f1d0"));
    }

    // Getters
    public int getRow() {

        return row;
    }

    public int getColumn() {

        return column;
    }
}