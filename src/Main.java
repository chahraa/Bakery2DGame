/*
Fight for a baked Good is a 2D game created using City physics Engine library and Java

This is the first milestone of the game , where a simple world is created , populated with different characters (baker,enemies,ingredients...), In order to win the game
the baker must collect the ingredients required for the recipe in order to be completed, and he must avoid any collisions with enemies (mad Carrot , Knife , or running cheese)

The player has 3 lives :
once he touches a knife he looses one (knife kills the baker)
once he touches mad carrot he instantly dies (carrot ruins the recipe)
once he gets shot by cheese he dies instantly as well (cheese does not go in banana bread)

The recipe that is created in this milestone is a banana bread , he must collect all ingredients in order to win this level

once all items collected , the game is won

* */


import game.Firstwindow;
import game.SoundController;

import javax.swing.*;
/**
 * The Main class launches the bakery game by showing the login window.
 */
public class Main {
    /**
     * Entry point of the game application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Firstwindow());
    }
}
