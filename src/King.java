import java.awt.*;

public class King {
    //VARIABLE DECLARATION SECTION
    //Here's where you state which variables you are going to use.
    public String name;                //holds the name of the hero
    public int Hypos;                //the x position
    public int Bxpos;                //the y position
    public int dx;                    //the speed of the hero in the x direction
    public int dy;                    //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;
    public Rectangle hitbox;
    public boolean isCarshing;
    // Henry

    //a boolean to denote if the hero is alive or dead.


    // METHOD DEFINITION SECTION

    // Constructor Definition
    // A constructor builds the object when called and sets variable values.


    //This is a SECOND constructor that takes 3 parameters.  This allows us to specify the hero's name and position when we build it.
    // if you put in a String, an int and an int the program will use this constructor instead of the one above.
    public King(int pXpos, int pYpos) {
        Bxpos = pXpos;
        Hypos = pYpos;
        dx = 1;
        dy = 0;
        width = 100;
        height = 60;
        isAlive = true;
        hitbox = new Rectangle(Bxpos, Hypos, width, height);

    } // constructor

    //The move method.  Everytime this is run (or "called") the hero's x position and y position change by dx and dy
    public void bounce() {
        if (Bxpos > 1000) {
            dx = -dx;
        }
        if (Bxpos < 0) {
            dx = -dx;
        }
        if (Hypos < 650) {
            dy = -dy;
            if (Hypos < 0) {
                dy = -dy;


            }
        }
    }


}
