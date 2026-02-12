package org.example;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // Ask the user for mode using a dialog instead of Scanner
        String modeInput = JOptionPane.showInputDialog("Choose mode: 1 = Easy, 2 = Hard");
        int mode = modeInput != null && modeInput.equals("2") ? 2 : 1;

        // Launch the GUI in the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new MazeGameUI(mode));
    }
}
