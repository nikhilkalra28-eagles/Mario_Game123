import java.awt.*;

public class Mario {
    String name;
    Image image;
    int xpos;
    int ypos;
    int speed;
    double dx;
    double dy;
    int width;
    int height;
    Rectangle hitbox;

    public Mario(){
        hitbox = new Rectangle(xpos,ypos, width,height);
        // convention for making a rectangle
    }

    public Mario(int xposInput, int yposInput, double dxInput, double dyInput, int widthInput, int heightInput){
       xpos = xposInput;
       ypos = yposInput;
       dx = dxInput;
       dy = dyInput;
       width = widthInput;
       height = heightInput;

       hitbox = new Rectangle(xpos,ypos, width,height);
       // Overload constructor = more than 1 constructor. muts give inputs
    }
    /*
    public void move(char key) {
        if (key == 'w') { // move forward
            ypos = ypos + speed;
        }
        if (key == 's') { // move backwards
            ypos = ypos - speed;
        }
        if (key == 'a') { // move left
            xpos = xpos - speed;
        }
        if (key == 'd') { // move right
            xpos = xpos + speed;
        }
*/
    public static void main(String[] args) {

    }
    }
