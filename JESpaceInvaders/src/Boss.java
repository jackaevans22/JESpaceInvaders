
import javax.swing.ImageIcon;

public class Boss extends Ship {

    private boolean movingRight = true;

    public Boss(int x, int y) {
        super(x, y, 150, 100, new ImageIcon("ds.png"));
    }

    public void moveBoss() {

        if (movingRight) {
            setX(getX() + 3);
        }
        else {
            setX(getX() - 3);
        }

        // Bounce off the left and right edges
        if (getX() <= 0) {
            movingRight = true;
        }

        if (getX() >= 1000 - getWidth()) {
            movingRight = false;
        }
    }
    
    
    
    public boolean hit(PlayerMissile sm) {
        if ((sm.getX() + sm.getWidth() > super.getX()
                && sm.getX() < super.getX() + super.getWidth())
                && (sm.getY() + sm.getHeight() > super.getY()
                && sm.getY() < super.getY() + super.getHeight())) {

            return true;
        }

        return false;
    }
}
