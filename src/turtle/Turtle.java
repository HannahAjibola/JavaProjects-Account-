package turtle;


import static turtle.Direction.*;

public class Turtle {
    private boolean penIsUp = true;
    private Direction currentDirection = NORTH;

    public boolean penIsUp(){
        return penIsUp = true;
    }

    public void movePen() {
        penIsUp = false;
    }

    public boolean penIsDown() {
        return penIsUp = false;
    }

    public void movePenUp() {
        penIsUp = true;
    }

    public Direction getCurrentDirection(){
        return currentDirection;
    }


    public void turnLeft(){
        currentDirection = currentDirection.turnLeft();
    }

   public void turnRight(){
       currentDirection =currentDirection.turnRight();
    }
}
